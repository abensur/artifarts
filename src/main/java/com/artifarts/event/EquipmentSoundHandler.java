package com.artifarts.event;

import com.artifarts.Artifarts;
import com.artifarts.item.WhoopeeItem;
import com.artifarts.sound.ArtifartsSounds;
import net.minecraft.client.Minecraft;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.entity.living.LivingTickEvent;
import top.theillusivec4.curios.api.CuriosApi;

import java.util.Optional;

/**
 * Sound Playback Handler for Artifarts mod.
 *
 * Listens to LivingTickEvent on the client side and plays sounds when cushions
 * are equipped in the "seat" slot via Curios API.
 *
 * Key features:
 * - Triggers every 200 ticks (~10 seconds in-game)
 * - Checks if equipped item is a WhoopeeItem cushion variant
 * - Plays the corresponding sound via SoundManager
 * - Master cushion plays all 8 sounds sequentially with 100ms delays
 *
 * Sound handling:
 * - Individual cushions: play their unique sound (wet_fart, silent_deadly, etc.)
 * - Master cushion: triggers playMasterSequence() to play all 8 sounds with staggered delays
 */
@Mod.EventBusSubscriber(modid = Artifarts.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public class EquipmentSoundHandler {
    private static int tickCounter = 0;
    private static final int TICK_INTERVAL = 200; // Check every 200 ticks (~10 seconds)
    private static final int SOUND_DELAY = 100; // Delay between master sounds in milliseconds

    /**
     * Listens to LivingTickEvent and checks for equipped cushions.
     * Only triggers every TICK_INTERVAL ticks to avoid excessive sound playback.
     *
     * @param event The LivingTickEvent
     */
    @SubscribeEvent
    public static void onLivingTick(LivingTickEvent event) {
        LivingEntity entity = event.getEntity();

        // Only run on client side
        if (entity.level == null || entity.level.isClientSide) {
            tickCounter++;

            // Check every TICK_INTERVAL ticks
            if (tickCounter >= TICK_INTERVAL) {
                tickCounter = 0;

                // Get the equipped item in the "seat" slot via Curios API
                Optional<top.theillusivec4.curios.api.CuriosApi.ICuriosItemHandler> handler =
                    CuriosApi.getCuriosHelper().getCuriosHandler(entity)
                        .flatMap(c -> c.findCurioStack("seat"));

                // Check if equipped item is a WhoopeeItem cushion
                if (handler.isPresent()) {
                    var itemStack = handler.get().getStacks().get(0);

                    if (!itemStack.isEmpty() && itemStack.getItem() instanceof WhoopeeItem) {
                        WhoopeeItem cushion = (WhoopeeItem) itemStack.getItem();
                        playSoundForCushion(cushion);
                    }
                }
            }
        }
    }

    /**
     * Plays the sound corresponding to the equipped cushion.
     * Handles master cushion specially by playing all 8 sounds with delays.
     *
     * @param cushion The WhoopeeItem to play a sound for
     */
    private static void playSoundForCushion(WhoopeeItem cushion) {
        String soundId = cushion.getSoundId();

        // Special handling for master cushion
        if (soundId.equals("artifarts:master")) {
            playMasterSequence();
        } else {
            // Play the individual cushion's sound
            playSoundById(soundId);
        }
    }

    /**
     * Plays all 8 sounds in sequence with staggered delays.
     * This creates a comedic "fart symphony" effect.
     */
    private static void playMasterSequence() {
        // Schedule each sound with a delay
        scheduleSound(ArtifartsSounds.WET_FART.get(), 0);
        scheduleSound(ArtifartsSounds.SILENT_DEADLY.get(), SOUND_DELAY);
        scheduleSound(ArtifartsSounds.HIGH_PITCHED_SQUEAK.get(), SOUND_DELAY * 2);
        scheduleSound(ArtifartsSounds.DEEP_RUMBLE.get(), SOUND_DELAY * 3);
        scheduleSound(ArtifartsSounds.RAPID_FIRE.get(), SOUND_DELAY * 4);
        scheduleSound(ArtifartsSounds.SLIDE_WHISTLE.get(), SOUND_DELAY * 5);
        scheduleSound(ArtifartsSounds.SQUEAKY_TOY.get(), SOUND_DELAY * 6);
        scheduleSound(ArtifartsSounds.THUNDER_CRACK.get(), SOUND_DELAY * 7);
    }

    /**
     * Schedules a sound to play after a delay.
     * Uses a separate thread to avoid blocking the game loop.
     *
     * @param soundEvent The SoundEvent to play
     * @param delayMs The delay in milliseconds before playing
     */
    private static void scheduleSound(SoundEvent soundEvent, long delayMs) {
        if (delayMs == 0) {
            playSoundEvent(soundEvent);
        } else {
            new Thread(() -> {
                try {
                    Thread.sleep(delayMs);
                    playSoundEvent(soundEvent);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }).start();
        }
    }

    /**
     * Plays a SoundEvent via the SoundManager.
     * Only plays if SoundManager is available.
     *
     * @param soundEvent The SoundEvent to play
     */
    private static void playSoundEvent(SoundEvent soundEvent) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft != null) {
            SoundManager soundManager = minecraft.getSoundManager();
            if (soundManager != null) {
                soundManager.play(net.minecraft.client.sounds.SimpleSoundInstance.forUI(soundEvent, 1.0F));
            }
        }
    }

    /**
     * Plays a sound by its string ID.
     * Converts the sound ID to a ResourceLocation and plays it via SoundManager.
     *
     * @param soundId The sound ID (e.g., "artifarts:wet_fart")
     */
    private static void playSoundById(String soundId) {
        // Parse the sound ID to extract namespace and path
        String[] parts = soundId.split(":");
        if (parts.length == 2) {
            // Look up the SoundEvent from the registry using the ID
            net.minecraft.resources.ResourceLocation location =
                new net.minecraft.resources.ResourceLocation(parts[0], parts[1]);

            // Retrieve the SoundEvent from the registry
            Optional<SoundEvent> soundEvent = net.minecraft.core.registries.BuiltInRegistries.SOUND_EVENT
                .getOptional(location);

            if (soundEvent.isPresent()) {
                playSoundEvent(soundEvent.get());
            }
        }
    }
}
