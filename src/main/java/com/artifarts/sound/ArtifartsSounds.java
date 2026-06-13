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
 * the allthefartium entry points at all 8 files in sounds.json, so the
 * game picks a random one each time it plays.
 */
public class ArtifartsSounds {
    public static final DeferredRegister<SoundEvent> SOUNDS =
        DeferredRegister.create(Registries.SOUND_EVENT, Artifarts.MOD_ID);

    public static final DeferredHolder<SoundEvent, SoundEvent> WET = register("wet");
    public static final DeferredHolder<SoundEvent, SoundEvent> NINJA = register("ninja");
    public static final DeferredHolder<SoundEvent, SoundEvent> SQUEAKY = register("squeaky");
    public static final DeferredHolder<SoundEvent, SoundEvent> THUNDER = register("thunder");
    public static final DeferredHolder<SoundEvent, SoundEvent> SMG = register("smg");
    public static final DeferredHolder<SoundEvent, SoundEvent> TRUMPET = register("trumpet");
    public static final DeferredHolder<SoundEvent, SoundEvent> ALARM = register("alarm");
    public static final DeferredHolder<SoundEvent, SoundEvent> HINDENBURG = register("hindenburg");
    public static final DeferredHolder<SoundEvent, SoundEvent> ALLTHEFARTIUM = register("allthefartium");

    private static DeferredHolder<SoundEvent, SoundEvent> register(String name) {
        return SOUNDS.register(name, () -> SoundEvent.createVariableRangeEvent(
            ResourceLocation.fromNamespaceAndPath(Artifarts.MOD_ID, name)));
    }
}
