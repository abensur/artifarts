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
        "wet_cushion", () -> new WhoopeeItem(ArtifartsSounds.WET_FART, new Item.Properties()));

    public static final DeferredItem<WhoopeeItem> SILENT_CUSHION = ITEMS.register(
        "silent_cushion", () -> new WhoopeeItem(ArtifartsSounds.SILENT_DEADLY, new Item.Properties()));

    public static final DeferredItem<WhoopeeItem> SQUEAKY_CUSHION = ITEMS.register(
        "squeaky_cushion", () -> new WhoopeeItem(ArtifartsSounds.HIGH_PITCHED_SQUEAK, new Item.Properties()));

    public static final DeferredItem<WhoopeeItem> RUMBLE_CUSHION = ITEMS.register(
        "rumble_cushion", () -> new WhoopeeItem(ArtifartsSounds.DEEP_RUMBLE, new Item.Properties()));

    public static final DeferredItem<WhoopeeItem> RAPID_CUSHION = ITEMS.register(
        "rapid_cushion", () -> new WhoopeeItem(ArtifartsSounds.RAPID_FIRE, new Item.Properties()));

    public static final DeferredItem<WhoopeeItem> TRUMPET_CUSHION = ITEMS.register(
        "trumpet_cushion", () -> new WhoopeeItem(ArtifartsSounds.TROUSER_TRUMPET, new Item.Properties()));

    public static final DeferredItem<WhoopeeItem> SIREN_CUSHION = ITEMS.register(
        "siren_cushion", () -> new WhoopeeItem(ArtifartsSounds.ALARM_FART, new Item.Properties()));

    public static final DeferredItem<WhoopeeItem> THUNDER_CUSHION = ITEMS.register(
        "thunder_cushion", () -> new WhoopeeItem(ArtifartsSounds.THUNDER_CRACK, new Item.Properties()));

    public static final DeferredItem<WhoopeeItem> MASTER_CUSHION = ITEMS.register(
        "master_cushion", () -> new WhoopeeItem(ArtifartsSounds.MASTER, new Item.Properties()));
}
