package com.artifarts.sound;

import com.artifarts.Artifarts;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/**
 * Sound registry for Artifarts mod.
 *
 * Nine sound events, 8 individual cushions and 1 master:
 * the allthefartium entry points at all 8 files in sounds.json, so the
 * game picks a random one each time it plays.
 */
public class ArtifartsSounds {
    public static final DeferredRegister<SoundEvent> SOUNDS =
        DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, Artifarts.MOD_ID);

    public static final RegistryObject<SoundEvent> WET = register("wet");
    public static final RegistryObject<SoundEvent> NINJA = register("ninja");
    public static final RegistryObject<SoundEvent> SQUEAKY = register("squeaky");
    public static final RegistryObject<SoundEvent> THUNDER = register("thunder");
    public static final RegistryObject<SoundEvent> SMG = register("smg");
    public static final RegistryObject<SoundEvent> TRUMPET = register("trumpet");
    public static final RegistryObject<SoundEvent> ALARM = register("alarm");
    public static final RegistryObject<SoundEvent> BOOTY = register("booty");
    public static final RegistryObject<SoundEvent> ALLTHEFARTIUM = register("allthefartium");

    private static RegistryObject<SoundEvent> register(String name) {
        return SOUNDS.register(name, () -> SoundEvent.createVariableRangeEvent(
            new ResourceLocation(Artifarts.MOD_ID, name)));
    }
}
