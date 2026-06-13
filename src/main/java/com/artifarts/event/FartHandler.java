package com.artifarts.event;

import com.artifarts.Artifarts;
import com.artifarts.attribute.ArtifartsAttributes;
import com.artifarts.item.WhoopeeItem;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import top.theillusivec4.curios.api.CuriosApi;

/**
 * Plays a cushion's fart when the player PRESSES sneak — like the Artifacts
 * Whoopee Cushion. Each shift-press has a chance to fart; the sound is the
 * one carried by whatever cushion sits in the "seat" Curio slot.
 *
 * Faithful to Artifacts: fires on the not-sneaking → sneaking transition
 * (not while held), server-side only, with a randomized pitch. The chance
 * comes from the equipped cushion's Flatulence attribute value.
 */
@EventBusSubscriber(modid = Artifarts.MOD_ID)
public class FartHandler {

    private static final String WAS_SNEAKING = "artifarts:was_sneaking";

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) {
            return;
        }

        boolean sneaking = player.isShiftKeyDown();
        boolean wasSneaking = player.getPersistentData().getBoolean(WAS_SNEAKING);
        player.getPersistentData().putBoolean(WAS_SNEAKING, sneaking);

        // only on the press transition, then roll against the Flatulence attribute
        if (!sneaking || wasSneaking) {
            return;
        }
        double chance = player.getAttributeValue(ArtifartsAttributes.FLATULENCE);
        if (chance <= 0.0 || player.getRandom().nextDouble() >= chance) {
            return;
        }

        CuriosApi.getCuriosInventory(player).ifPresent(inv ->
            inv.findCurios("seat").stream()
                .map(result -> result.stack())
                .filter(stack -> stack.getItem() instanceof WhoopeeItem)
                .findFirst()
                .ifPresent(stack -> {
                    WhoopeeItem cushion = (WhoopeeItem) stack.getItem();
                    float pitch = 0.9F + player.getRandom().nextFloat() * 0.2F;
                    player.level().playSound(null, player, cushion.getSound(),
                        SoundSource.PLAYERS, 1.0F, pitch);
                }));
    }
}
