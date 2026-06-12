package com.artifarts.sound;

import com.artifarts.Artifarts;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.RegistryObject;

/**
 * Sound registry for Artifarts mod.
 *
 * Contains 9 sound events, 8 individual and 1 master:
 * - wet_fart: wet, squishy sound
 * - silent_deadly: suspiciously quiet
 * - high_pitched_squeak: shrill squeak
 * - deep_rumble: low bass rumble
 * - rapid_fire: machine-gun farts
 * - slide_whistle: descending slide
 * - squeaky_toy: toy squeaker
 * - thunder_crack: loud boom
 * - master: plays all 8 sounds in sequence (handled by event handler)
 *
 * Sound IDs MUST match:
 * - keys in sounds.json (e.g., "artifarts:wet_fart")
 * - soundIds in WhoopeeItem instances (ArtifactsItems.java)
 * - OGG file names in assets/artifarts/sounds/artifarts/
 */
public class ArtifartsSounds {
    public static final DeferredRegister<SoundEvent> SOUNDS = DeferredRegister.create(
        net.minecraft.core.registries.BuiltInRegistries.SOUND_EVENT,
        Artifarts.MOD_ID
    );

    // Individual sounds
    public static final RegistryObject<SoundEvent> WET_FART = registerSound("wet_fart");
    public static final RegistryObject<SoundEvent> SILENT_DEADLY = registerSound("silent_deadly");
    public static final RegistryObject<SoundEvent> HIGH_PITCHED_SQUEAK = registerSound("high_pitched_squeak");
    public static final RegistryObject<SoundEvent> DEEP_RUMBLE = registerSound("deep_rumble");
    public static final RegistryObject<SoundEvent> RAPID_FIRE = registerSound("rapid_fire");
    public static final RegistryObject<SoundEvent> SLIDE_WHISTLE = registerSound("slide_whistle");
    public static final RegistryObject<SoundEvent> SQUEAKY_TOY = registerSound("squeaky_toy");
    public static final RegistryObject<SoundEvent> THUNDER_CRACK = registerSound("thunder_crack");

    // Master sound (plays all 8 in sequence via event handler)
    public static final RegistryObject<SoundEvent> MASTER = registerSound("master");

    /**
     * Helper method to register a sound event.
     *
     * @param name The sound ID (without namespace, e.g., "wet_fart")
     * @return RegistryObject wrapping the SoundEvent
     */
    private static RegistryObject<SoundEvent> registerSound(String name) {
        return SOUNDS.register(name, () -> SoundEvent.createFixedRangeEvent(
            new ResourceLocation(Artifarts.MOD_ID, name),
            16.0F // Sound range in blocks
        ));
    }
}
