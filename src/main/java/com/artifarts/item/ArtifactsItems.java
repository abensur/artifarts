package com.artifarts.item;

import com.artifarts.Artifarts;
import com.artifarts.sound.ArtifartsSounds;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Item registry for Artifarts mod.
 *
 * Nine Whoopee Cushion variants, each wired to its own sound event.
 * Item names MUST match texture file names in assets/artifarts/textures/item/
 */
public class ArtifactsItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Artifarts.MOD_ID);

    public static final DeferredItem<WhoopeeItem> WET_CUSHION = ITEMS.register(
        "wet_cushion", () -> new WhoopeeItem(ArtifartsSounds.WET, new Item.Properties()));

    public static final DeferredItem<WhoopeeItem> NINJA_CUSHION = ITEMS.register(
        "ninja_cushion", () -> new WhoopeeItem(ArtifartsSounds.NINJA, new Item.Properties()));

    public static final DeferredItem<WhoopeeItem> SQUEAKY_CUSHION = ITEMS.register(
        "squeaky_cushion", () -> new WhoopeeItem(ArtifartsSounds.SQUEAKY, new Item.Properties()));

    public static final DeferredItem<WhoopeeItem> THUNDER_CUSHION = ITEMS.register(
        "thunder_cushion", () -> new WhoopeeItem(ArtifartsSounds.THUNDER, new Item.Properties()));

    public static final DeferredItem<WhoopeeItem> SMG_CUSHION = ITEMS.register(
        "smg_cushion", () -> new WhoopeeItem(ArtifartsSounds.SMG, new Item.Properties()));

    public static final DeferredItem<WhoopeeItem> TRUMPET_CUSHION = ITEMS.register(
        "trumpet_cushion", () -> new WhoopeeItem(ArtifartsSounds.TRUMPET, new Item.Properties()));

    public static final DeferredItem<WhoopeeItem> ALARM_CUSHION = ITEMS.register(
        "alarm_cushion", () -> new WhoopeeItem(ArtifartsSounds.ALARM, new Item.Properties()));

    public static final DeferredItem<WhoopeeItem> HINDENBURG_CUSHION = ITEMS.register(
        "hindenburg_cushion", () -> new WhoopeeItem(ArtifartsSounds.HINDENBURG, new Item.Properties()));

    public static final DeferredItem<WhoopeeItem> ALLTHEFARTIUM_CUSHION = ITEMS.register(
        "allthefartium_cushion", () -> new WhoopeeItem(ArtifartsSounds.ALLTHEFARTIUM, new Item.Properties()));
}
