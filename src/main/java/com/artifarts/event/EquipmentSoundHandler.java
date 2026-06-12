package com.artifarts.event;

import com.artifarts.Artifarts;
import com.artifarts.item.WhoopeeItem;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import top.theillusivec4.curios.api.event.CurioChangeEvent;

/**
 * Plays each cushion's fart when it lands in the "seat" slot.
 *
 * CurioChangeEvent fires server-side on any slot change (GUI drag,
 * right-click equip, commands), so every equip path farts exactly once.
 */
@EventBusSubscriber(modid = Artifarts.MOD_ID)
public class EquipmentSoundHandler {

    @SubscribeEvent
    public static void onCurioChange(CurioChangeEvent event) {
        if (!"seat".equals(event.getIdentifier())) {
            return;
        }
        ItemStack to = event.getTo();
        if (!(to.getItem() instanceof WhoopeeItem cushion) || ItemStack.isSameItem(to, event.getFrom())) {
            return;
        }
        LivingEntity entity = event.getEntity();
        if (!entity.level().isClientSide()) {
            entity.level().playSound(null, entity.blockPosition(), cushion.getSound(),
                SoundSource.PLAYERS, 1.0f, 1.0f);
        }
    }
}
