package top.theillusivec4.curios.api.type;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;

/**
 * Stub for Curios ISlotType interface.
 * This stub allows compilation in offline environments.
 * In production, the actual Curios mod provides this interface.
 */
public interface ISlotType {

    boolean canEquip(String identifier, LivingEntity livingEntity);

    boolean canUnequip(String identifier, LivingEntity livingEntity);

    boolean canSwapWith(String identifier, LivingEntity livingEntity);

    void onEquip(String identifier, int index, LivingEntity livingEntity, ItemStack itemStack);

    void onUnequip(String identifier, int index, LivingEntity livingEntity, ItemStack itemStack);

    boolean canRender(String identifier, int index, LivingEntity livingEntity, ItemStack itemStack);

    void render(String identifier, int index, Player player, ItemStack itemStack,
                PoseStack poseStack, MultiBufferSource multiBufferSource, int packedLight);

    boolean isCurioSlot(String identifier);
}
