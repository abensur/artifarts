package com.artifarts.item;

import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import com.artifarts.Artifarts;

/**
 * Item registry for Artifarts mod.
 *
 * Contains 9 Whoopee Cushion variants, each with a unique sound:
 * - wet_cushion → "artifarts:wet_fart"
 * - silent_cushion → "artifarts:silent_deadly"
 * - squeaky_cushion → "artifarts:high_pitched_squeak"
 * - rumble_cushion → "artifarts:deep_rumble"
 * - rapid_cushion → "artifarts:rapid_fire"
 * - slide_cushion → "artifarts:slide_whistle"
 * - toy_cushion → "artifarts:squeaky_toy"
 * - thunder_cushion → "artifarts:thunder_crack"
 * - master_cushion → "artifarts:master"
 *
 * Item names MUST match texture file names in assets/artifarts/textures/item/
 * Sound IDs are registered in Task 4 (ArtifactsSounds.java)
 */
public class ArtifactsItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Artifarts.MOD_ID);

    // Wet Cushion - wet, squishy fart sound
    public static final DeferredItem<WhoopeeItem> WET_CUSHION = ITEMS.register(
        "wet_cushion",
        () -> new WhoopeeItem("artifarts:wet_fart", new Item.Properties())
    );

    // Silent Cushion - deadly silent but... not really
    public static final DeferredItem<WhoopeeItem> SILENT_CUSHION = ITEMS.register(
        "silent_cushion",
        () -> new WhoopeeItem("artifarts:silent_deadly", new Item.Properties())
    );

    // Squeaky Cushion - high-pitched squeak
    public static final DeferredItem<WhoopeeItem> SQUEAKY_CUSHION = ITEMS.register(
        "squeaky_cushion",
        () -> new WhoopeeItem("artifarts:high_pitched_squeak", new Item.Properties())
    );

    // Rumble Cushion - deep, low rumble
    public static final DeferredItem<WhoopeeItem> RUMBLE_CUSHION = ITEMS.register(
        "rumble_cushion",
        () -> new WhoopeeItem("artifarts:deep_rumble", new Item.Properties())
    );

    // Rapid Cushion - rapid-fire farts
    public static final DeferredItem<WhoopeeItem> RAPID_CUSHION = ITEMS.register(
        "rapid_cushion",
        () -> new WhoopeeItem("artifarts:rapid_fire", new Item.Properties())
    );

    // Slide Cushion - slide whistle effect
    public static final DeferredItem<WhoopeeItem> SLIDE_CUSHION = ITEMS.register(
        "slide_cushion",
        () -> new WhoopeeItem("artifarts:slide_whistle", new Item.Properties())
    );

    // Toy Cushion - squeaky toy sound
    public static final DeferredItem<WhoopeeItem> TOY_CUSHION = ITEMS.register(
        "toy_cushion",
        () -> new WhoopeeItem("artifarts:squeaky_toy", new Item.Properties())
    );

    // Thunder Cushion - loud thunder crack
    public static final DeferredItem<WhoopeeItem> THUNDER_CUSHION = ITEMS.register(
        "thunder_cushion",
        () -> new WhoopeeItem("artifarts:thunder_crack", new Item.Properties())
    );

    // Master Cushion - the ultimate sound
    public static final DeferredItem<WhoopeeItem> MASTER_CUSHION = ITEMS.register(
        "master_cushion",
        () -> new WhoopeeItem("artifarts:master", new Item.Properties())
    );
}
