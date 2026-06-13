package com.artifarts.item;

import com.artifarts.Artifarts;
import com.artifarts.attribute.ArtifartsAttributes;
import java.util.List;
import java.util.function.Supplier;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import top.theillusivec4.curios.api.CurioAttributeModifiers;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.common.CuriosRegistry;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

/**
 * A Whoopee Cushion variant, equippable in the Curios "seat" slot.
 *
 * Three ways to fart, all faithful to / inspired by the Artifacts cushion:
 * - On SNEAK-press, with a chance equal to its Flatulence value (see FartHandler).
 * - On EQUIP into the seat slot, every time (see EquipmentSoundHandler).
 * - On right-click while HELD in hand — a deliberate handheld toot (use()).
 *
 * The Flatulence value is a real attribute modifier carried as a default data
 * component, so Curios shows "When equipped: +X Flatulence" on every stack
 * (crafted, creative, /give) and applies it on equip.
 */
public class WhoopeeItem extends Item implements ICurioItem {

    private static final ResourceLocation FLATULENCE_MODIFIER_ID =
        ResourceLocation.fromNamespaceAndPath(Artifarts.MOD_ID, "flatulence_seat");

    private final Supplier<SoundEvent> sound;
    private final double flatulence;
    private final ChatFormatting nameColor;

    public WhoopeeItem(Supplier<SoundEvent> sound, double flatulence, ChatFormatting nameColor,
                       Item.Properties properties) {
        super(properties);
        this.sound = sound;
        this.flatulence = flatulence;
        this.nameColor = nameColor;
    }

    /**
     * Builds a cushion whose Flatulence modifier is a default data component —
     * so the tooltip line and the equipped effect are present on EVERY stack.
     */
    public static WhoopeeItem create(Supplier<SoundEvent> sound, double flatulence, ChatFormatting nameColor) {
        Item.Properties properties = new Item.Properties().component(
            CuriosRegistry.CURIO_ATTRIBUTE_MODIFIERS.get(),
            CurioAttributeModifiers.builder()
                .add(ArtifartsAttributes.FLATULENCE,
                    new AttributeModifier(FLATULENCE_MODIFIER_ID, flatulence, AttributeModifier.Operation.ADD_VALUE),
                    "seat")
                .build());
        return new WhoopeeItem(sound, flatulence, nameColor, properties);
    }

    public SoundEvent getSound() {
        return sound.get();
    }

    public double getFlatulence() {
        return flatulence;
    }

    /** Right-click never equips — equip by dragging into the seat slot; right-click is a handheld toot. */
    @Override
    public boolean canEquipFromUse(SlotContext slotContext, ItemStack stack) {
        return false;
    }

    /** Handheld toot: right-clicking the cushion in hand farts on the spot. */
    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack held = player.getItemInHand(hand);
        if (!level.isClientSide()) {
            float pitch = 0.9F + player.getRandom().nextFloat() * 0.2F;
            level.playSound(null, player, getSound(), SoundSource.PLAYERS, 1.0F, pitch);
        }
        player.swing(hand);
        return InteractionResultHolder.sidedSuccess(held, level.isClientSide());
    }

    @Override
    public Component getName(ItemStack stack) {
        return Component.translatable(getDescriptionId(stack)).withStyle(nameColor);
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltip,
                                TooltipFlag flag) {
        tooltip.add(Component.translatable("tooltip.artifarts.increases_flatulence")
            .withStyle(ChatFormatting.GRAY));
        super.appendHoverText(stack, context, tooltip, flag);
    }
}
