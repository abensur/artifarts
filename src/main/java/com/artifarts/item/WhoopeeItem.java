package com.artifarts.item;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.List;
import java.util.Locale;
import java.util.function.Supplier;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

/**
 * A Whoopee Cushion variant, equippable in the Curios "seat" slot.
 *
 * Three ways to fart:
 * - SNEAK-press while equipped, with a chance equal to its Flatulence (FartHandler).
 * - EQUIP into the seat slot, every time (EquipmentSoundHandler).
 * - Right-click while HELD — a deliberate handheld toot (use()).
 *
 * The "When equipped: +X Flatulence" line is drawn here in gray/blue to match
 * the Artifacts tooltip — Curios' own attribute tooltip renders the header in
 * gold, so we don't route Flatulence through a Curios attribute modifier; the
 * sneak chance reads getFlatulence() directly (see FartHandler).
 */
public class WhoopeeItem extends Item implements ICurioItem {

    private static final DecimalFormat FLATULENCE_FORMAT =
        new DecimalFormat("#.##", DecimalFormatSymbols.getInstance(Locale.ROOT));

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

    public static WhoopeeItem create(Supplier<SoundEvent> sound, double flatulence, ChatFormatting nameColor) {
        return new WhoopeeItem(sound, flatulence, nameColor, new Item.Properties().stacksTo(1));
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
        tooltip.add(Component.empty());
        tooltip.add(Component.translatable("curios.modifiers.seat").withStyle(ChatFormatting.GRAY));
        tooltip.add(Component.translatable("attribute.modifier.plus.0",
                FLATULENCE_FORMAT.format(flatulence),
                Component.translatable("attribute.name.artifarts.flatulence"))
            .withStyle(ChatFormatting.BLUE));
        super.appendHoverText(stack, context, tooltip, flag);
    }
}
