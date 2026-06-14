package com.artifarts.event;

import com.artifarts.Artifarts;
import com.artifarts.item.WhoopeeItem;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import top.theillusivec4.curios.api.event.CurioChangeEvent;

/**
 * Plays a cushion's fart the moment it lands in the "seat" slot — like the
 * Artifacts Whoopee Cushion's equip sound. CurioChangeEvent fires on every
 * equip path (GUI drag, command, swap), so equipping always toots once.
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
                SoundSource.PLAYERS, 1.0F, 1.0F);
        }
    }
}
