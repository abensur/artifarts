package com.artifarts.item;

import net.minecraft.world.item.Item;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * WhoopeeItem represents a Whoopee Cushion variant.
 *
 * Each variant has:
 * - A unique name (e.g., "wet_cushion")
 * - A sound ID (e.g., "artifarts:wet_fart") used by the sound handler
 *
 * When equipped via Curios mod, it triggers sound events.
 */
public class WhoopeeItem extends Item {
    private static final Logger LOGGER = LoggerFactory.getLogger(WhoopeeItem.class);
    private final String soundId;

    public WhoopeeItem(String soundId, Item.Properties properties) {
        super(properties);
        this.soundId = soundId;
    }

    /**
     * Gets the sound ID for this cushion variant.
     * Used by the sound handler to play the correct sound.
     *
     * @return the Minecraft sound ID (e.g., "artifarts:wet_fart")
     */
    public String getSoundId() {
        return soundId;
    }
}
