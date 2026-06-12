package com.artifarts.curio;

import com.artifarts.Artifarts;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.bus.api.SubscribeEvent;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.type.ISlotType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Registers the "seat" Curio slot for equipping cushion items.
 *
 * The "seat" slot allows players to equip Whoopee Cushion variants as wearable armor.
 * This handler:
 * - Registers the slot with Curios API during common setup
 * - Provides a simple ICurioType implementation for seat equipment
 * - Delegates sound/rendering to separate handlers
 */
@EventBusSubscriber(modid = Artifarts.MOD_ID, bus = EventBusSubscriber.Bus.MOD)
public class SeatSlotHandler {
    private static final Logger LOGGER = LoggerFactory.getLogger(SeatSlotHandler.class);

    /**
     * Common setup event listener.
     * Registers the "seat" slot with Curios API.
     */
    @SubscribeEvent
    public static void onCommonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            try {
                // Register the "seat" slot with Curios API
                CuriosApi.registerSlotType("seat", new SimpleSeatSlotType());
                LOGGER.info("Seat slot registered successfully");
            } catch (Exception e) {
                LOGGER.error("Failed to register seat slot", e);
            }
        });
    }

    /**
     * Simple implementation of ICurioType for the seat slot.
     * Allows equipping cushions with default behaviors.
     */
    public static class SimpleSeatSlotType implements ISlotType {
        @Override
        public boolean canEquip(String identifier, net.minecraft.world.entity.LivingEntity livingEntity) {
            return true;
        }

        @Override
        public boolean canUnequip(String identifier, net.minecraft.world.entity.LivingEntity livingEntity) {
            return true;
        }

        @Override
        public boolean canSwapWith(String identifier, net.minecraft.world.entity.LivingEntity livingEntity) {
            return true;
        }

        @Override
        public void onEquip(String identifier, int index, net.minecraft.world.entity.LivingEntity livingEntity, net.minecraft.world.item.ItemStack itemStack) {
            // Placeholder: Sound playback handled by separate sound handler
        }

        @Override
        public void onUnequip(String identifier, int index, net.minecraft.world.entity.LivingEntity livingEntity, net.minecraft.world.item.ItemStack itemStack) {
            // Placeholder: Sound playback handled by separate sound handler
        }

        @Override
        public boolean canRender(String identifier, int index, net.minecraft.world.entity.LivingEntity livingEntity, net.minecraft.world.item.ItemStack itemStack) {
            return true;
        }

        @Override
        public void render(String identifier, int index, net.minecraft.world.entity.player.Player player, net.minecraft.world.item.ItemStack itemStack,
                          com.mojang.blaze3d.vertex.PoseStack poseStack, net.minecraft.client.renderer.MultiBufferSource multiBufferSource, int packedLight) {
            // Placeholder: Rendering handled by separate render handler
        }

        @Override
        public boolean isCurioSlot(String identifier) {
            return "seat".equals(identifier);
        }
    }
}
