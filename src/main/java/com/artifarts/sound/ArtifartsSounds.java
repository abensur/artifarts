package com.artifarts.sound;

import com.artifarts.Artifarts;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Sound registry for Artifarts mod.
 *
 * Nine sound events, 8 individual cushions and 1 master:
 * the master entry points at all 8 files in sounds.json, so the
 * game picks a random one each time it plays.
 */
public class ArtifartsSounds {
    public static final DeferredRegister<SoundEvent> SOUNDS =
        DeferredRegister.create(Registries.SOUND_EVENT, Artifarts.MOD_ID);

    public static final DeferredHolder<SoundEvent, SoundEvent> WET_FART = register("wet_fart");
    public static final DeferredHolder<SoundEvent, SoundEvent> SILENT_DEADLY = register("silent_deadly");
    public static final DeferredHolder<SoundEvent, SoundEvent> HIGH_PITCHED_SQUEAK = register("high_pitched_squeak");
    public static final DeferredHolder<SoundEvent, SoundEvent> DEEP_RUMBLE = register("deep_rumble");
    public static final DeferredHolder<SoundEvent, SoundEvent> RAPID_FIRE = register("rapid_fire");
    public static final DeferredHolder<SoundEvent, SoundEvent> TROUSER_TRUMPET = register("trouser_trumpet");
    public static final DeferredHolder<SoundEvent, SoundEvent> ALARM_FART = register("alarm_fart");
    public static final DeferredHolder<SoundEvent, SoundEvent> THUNDER_CRACK = register("thunder_crack");
    public static final DeferredHolder<SoundEvent, SoundEvent> MASTER = register("master");

    private static DeferredHolder<SoundEvent, SoundEvent> register(String name) {
        return SOUNDS.register(name, () -> SoundEvent.createVariableRangeEvent(
            ResourceLocation.fromNamespaceAndPath(Artifarts.MOD_ID, name)));
    }
}
