package com.artifarts.event;

import com.artifarts.Artifarts;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Sound Playback Handler for Artifarts mod.
 *
 * Placeholder for Curios API integration.
 * When Curios mod is available at runtime, this handler will:
 * - Listen to LivingTickEvent on the client side
 * - Play sounds when cushions are equipped in the "seat" slot via Curios API
 * - Handle master cushion by playing all 8 sounds sequentially
 *
 * For now, this is a stub to allow offline compilation.
 */
public class EquipmentSoundHandler {
    private static final Logger LOGGER = LoggerFactory.getLogger(EquipmentSoundHandler.class);

    // Note: Full implementation requires Curios API at runtime
    // This stub allows the mod to compile without the Curios dependency
}
