package com.artifarts.item;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.level.Level;

/**
 * WhoopeeItem represents a Whoopee Cushion variant.
 *
 * Each variant has:
 * - A unique name (e.g., "wet_cushion")
 * - A sound ID (e.g., "artifarts:wet_fart") used by the sound handler
 *
 * When right-clicked in hand, it triggers a sound event (Task 9 handles this).
 */
public class WhoopeeItem extends Item {
    private final String soundId;

    public WhoopeeItem(String soundId, Item.Properties properties) {
        super(properties);
        this.soundId = soundId;
    }

    /**
     * Gets the sound ID for this cushion variant.
     * Used by the sound handler (Task 9) to play the correct sound.
     *
     * @return the Minecraft sound ID (e.g., "artifarts:wet_fart")
     */
    public String getSoundId() {
        return soundId;
    }

    /**
     * Called when the item is right-clicked in hand.
     * The actual sound playback is handled by the sound handler (Task 9).
     */
    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        // Placeholder: Task 9 will implement the sound playback logic
        return InteractionResultHolder.success(player.getItemInHand(hand));
    }
}
