package com.artifarts.item;

import java.util.function.Supplier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

/**
 * A Whoopee Cushion variant, equippable in the Curios "seat" slot.
 *
 * Each variant carries its own fart SoundEvent, played when the
 * cushion is equipped. Curios picks the item up automatically because
 * it implements ICurioItem; the "seat" slot accepts it via the
 * curios:seat item tag.
 */
public class WhoopeeItem extends Item implements ICurioItem {
    private final Supplier<SoundEvent> sound;

    public WhoopeeItem(Supplier<SoundEvent> sound, Item.Properties properties) {
        super(properties);
        this.sound = sound;
    }

    public SoundEvent getSound() {
        return sound.get();
    }

    @Override
    public boolean canEquipFromUse(SlotContext slotContext, ItemStack stack) {
        return true;
    }
}
