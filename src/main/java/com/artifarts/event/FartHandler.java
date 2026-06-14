package com.artifarts.event;

import com.artifarts.Artifarts;
import com.artifarts.item.WhoopeeItem;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import top.theillusivec4.curios.api.CuriosApi;

/**
 * Plays a cushion's fart when the player PRESSES sneak — like the Artifacts
 * Whoopee Cushion. Fires on the not-sneaking -> sneaking transition (not while
 * held), server-side, with a chance equal to the equipped cushion's Flatulence.
 */
@EventBusSubscriber(modid = Artifarts.MOD_ID)
public class FartHandler {

    private static final String WAS_SNEAKING = "artifarts:was_sneaking";

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }

        Player player = event.player;
        if (player.level().isClientSide()) {
            return;
        }

        boolean sneaking = player.isShiftKeyDown();
        boolean wasSneaking = player.getPersistentData().getBoolean(WAS_SNEAKING);
        player.getPersistentData().putBoolean(WAS_SNEAKING, sneaking);

        // only on the press transition
        if (!sneaking || wasSneaking) {
            return;
        }

        CuriosApi.getCuriosInventory(player).ifPresent(inv ->
            inv.findCurios("seat").stream()
                .map(result -> result.stack())
                .filter(stack -> stack.getItem() instanceof WhoopeeItem)
                .findFirst()
                .ifPresent(stack -> {
                    WhoopeeItem cushion = (WhoopeeItem) stack.getItem();
                    if (player.getRandom().nextDouble() < cushion.getFlatulence()) {
                        float pitch = 0.9F + player.getRandom().nextFloat() * 0.2F;
                        player.level().playSound(null, player, cushion.getSound(),
                            SoundSource.PLAYERS, 1.0F, pitch);
                    }
                }));
    }
}
