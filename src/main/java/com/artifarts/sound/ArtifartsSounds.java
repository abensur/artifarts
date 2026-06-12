package com.artifarts.sound;

import com.artifarts.Artifarts;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Sound registry for Artifarts mod.
 *
 * Note: This is a simplified stub for offline compilation.
 * Full implementation requires Curios API and proper registration with NeoForge.
 *
 * Contains 9 sound events, 8 individual and 1 master:
 * - wet_fart: wet, squishy sound
 * - silent_deadly: suspiciously quiet
 * - high_pitched_squeak: shrill squeak
 * - deep_rumble: low bass rumble
 * - rapid_fire: machine-gun farts
 * - slide_whistle: descending slide
 * - squeaky_toy: toy squeaker
 * - thunder_crack: loud boom
 * - master: plays all 8 sounds in sequence (handled by event handler)
 */
public class ArtifartsSounds {
    private static final Logger LOGGER = LoggerFactory.getLogger(ArtifartsSounds.class);

    // Sound events - would be properly registered with DeferredRegister in full implementation
    public static final String WET_FART_ID = "artifarts:wet_fart";
    public static final String SILENT_DEADLY_ID = "artifarts:silent_deadly";
    public static final String HIGH_PITCHED_SQUEAK_ID = "artifarts:high_pitched_squeak";
    public static final String DEEP_RUMBLE_ID = "artifarts:deep_rumble";
    public static final String RAPID_FIRE_ID = "artifarts:rapid_fire";
    public static final String SLIDE_WHISTLE_ID = "artifarts:slide_whistle";
    public static final String SQUEAKY_TOY_ID = "artifarts:squeaky_toy";
    public static final String THUNDER_CRACK_ID = "artifarts:thunder_crack";
    public static final String MASTER_ID = "artifarts:master";

    public ArtifartsSounds() {
        LOGGER.info("ArtifartsSounds initialized - stub mode");
    }
}
