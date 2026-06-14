package com.artifarts.item;

import com.artifarts.Artifarts;
import com.artifarts.sound.ArtifartsSounds;
import net.minecraft.ChatFormatting;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/**
 * Registers all Whoopee Cushion variants. Each carries its own sound, a
 * Flatulence value (sneak-fart chance, shown in tooltip) and a name color.
 */
public class ArtifactsItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, Artifarts.MOD_ID);

    public static final RegistryObject<WhoopeeItem> WET_CUSHION = ITEMS.register(
        "wet_cushion", () -> WhoopeeItem.create(ArtifartsSounds.WET, 0.12, ChatFormatting.AQUA));
    public static final RegistryObject<WhoopeeItem> NINJA_CUSHION = ITEMS.register(
        "ninja_cushion", () -> WhoopeeItem.create(ArtifartsSounds.NINJA, 0.08, ChatFormatting.AQUA));
    public static final RegistryObject<WhoopeeItem> SQUEAKY_CUSHION = ITEMS.register(
        "squeaky_cushion", () -> WhoopeeItem.create(ArtifartsSounds.SQUEAKY, 0.10, ChatFormatting.AQUA));
    public static final RegistryObject<WhoopeeItem> THUNDER_CUSHION = ITEMS.register(
        "thunder_cushion", () -> WhoopeeItem.create(ArtifartsSounds.THUNDER, 0.14, ChatFormatting.AQUA));
    public static final RegistryObject<WhoopeeItem> SMG_CUSHION = ITEMS.register(
        "smg_cushion", () -> WhoopeeItem.create(ArtifartsSounds.SMG, 0.16, ChatFormatting.AQUA));
    public static final RegistryObject<WhoopeeItem> TRUMPET_CUSHION = ITEMS.register(
        "trumpet_cushion", () -> WhoopeeItem.create(ArtifartsSounds.TRUMPET, 0.12, ChatFormatting.AQUA));
    public static final RegistryObject<WhoopeeItem> ALARM_CUSHION = ITEMS.register(
        "alarm_cushion", () -> WhoopeeItem.create(ArtifartsSounds.ALARM, 0.10, ChatFormatting.AQUA));
    public static final RegistryObject<WhoopeeItem> BOOTY_CUSHION = ITEMS.register(
        "booty_cushion", () -> WhoopeeItem.create(ArtifartsSounds.BOOTY, 0.16, ChatFormatting.AQUA));
    public static final RegistryObject<WhoopeeItem> ALLTHEFARTIUM_CUSHION = ITEMS.register(
        "allthefartium_cushion", () -> WhoopeeItem.create(ArtifartsSounds.ALLTHEFARTIUM, 0.16, ChatFormatting.LIGHT_PURPLE));
}
