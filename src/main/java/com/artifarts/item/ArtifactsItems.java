package com.artifarts.item;

import com.artifarts.Artifarts;
import com.artifarts.sound.ArtifartsSounds;
import net.minecraft.ChatFormatting;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Registers all Whoopee Cushion variants. Each carries its own sound, a
 * Flatulence value (sneak-fart chance, shown in tooltip) and a name color.
 */
public class ArtifactsItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Artifarts.MOD_ID);

    public static final DeferredItem<WhoopeeItem> WET_CUSHION = ITEMS.register(
        "wet_cushion", () -> WhoopeeItem.create(ArtifartsSounds.WET, 0.12, ChatFormatting.BLUE));
    public static final DeferredItem<WhoopeeItem> NINJA_CUSHION = ITEMS.register(
        "ninja_cushion", () -> WhoopeeItem.create(ArtifartsSounds.NINJA, 0.08, ChatFormatting.BLUE));
    public static final DeferredItem<WhoopeeItem> SQUEAKY_CUSHION = ITEMS.register(
        "squeaky_cushion", () -> WhoopeeItem.create(ArtifartsSounds.SQUEAKY, 0.10, ChatFormatting.BLUE));
    public static final DeferredItem<WhoopeeItem> THUNDER_CUSHION = ITEMS.register(
        "thunder_cushion", () -> WhoopeeItem.create(ArtifartsSounds.THUNDER, 0.14, ChatFormatting.BLUE));
    public static final DeferredItem<WhoopeeItem> SMG_CUSHION = ITEMS.register(
        "smg_cushion", () -> WhoopeeItem.create(ArtifartsSounds.SMG, 0.16, ChatFormatting.BLUE));
    public static final DeferredItem<WhoopeeItem> TRUMPET_CUSHION = ITEMS.register(
        "trumpet_cushion", () -> WhoopeeItem.create(ArtifartsSounds.TRUMPET, 0.12, ChatFormatting.BLUE));
    public static final DeferredItem<WhoopeeItem> ALARM_CUSHION = ITEMS.register(
        "alarm_cushion", () -> WhoopeeItem.create(ArtifartsSounds.ALARM, 0.10, ChatFormatting.BLUE));
    public static final DeferredItem<WhoopeeItem> BOOTY_CUSHION = ITEMS.register(
        "booty_cushion", () -> WhoopeeItem.create(ArtifartsSounds.BOOTY, 0.16, ChatFormatting.BLUE));
    public static final DeferredItem<WhoopeeItem> ALLTHEFARTIUM_CUSHION = ITEMS.register(
        "allthefartium_cushion", () -> WhoopeeItem.create(ArtifartsSounds.ALLTHEFARTIUM, 0.16, ChatFormatting.LIGHT_PURPLE));
}
