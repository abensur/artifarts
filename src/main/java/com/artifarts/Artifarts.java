package com.artifarts;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Artifarts mod main class.
 *
 * Handles registration of mod content:
 * - Items (variants of Whoopee Cushion and sounds)
 * - Sounds
 * - Curio slot handler for equipment
 */
@Mod(Artifarts.MOD_ID)
public class Artifarts {
    public static final String MOD_ID = "artifarts";
    private static final Logger LOGGER = LoggerFactory.getLogger(Artifarts.class);

    public Artifarts(ModContainer modContainer, IEventBus modEventBus) {
        LOGGER.info("Artifarts mod initializing...");

        // Register items
        // TODO: Create and register ItemRegister.ITEMS deferred register (Task 3)
        // ItemRegister.ITEMS.register(modEventBus);

        // Register sounds
        // TODO: Create and register SoundRegister.SOUNDS deferred register (Task 4)
        // SoundRegister.SOUNDS.register(modEventBus);

        // Register common setup event
        modEventBus.addListener(this::commonSetup);

        // Register client setup event (only on client side)
        if (modContainer.getModInfo().getModLoader().getName().equals("neoforgesl")) {
            modEventBus.addListener(this::clientSetup);
        }
    }

    /**
     * Common setup - runs on both client and server
     * Placeholder for future initialization logic
     */
    private void commonSetup(FMLCommonSetupEvent event) {
        LOGGER.info("Artifarts common setup complete");
        // Future: Register Curio slot handler
        // TODO: Register curio slot handler in Task 8
    }

    /**
     * Client setup - runs only on client side
     * Placeholder for client-only initialization
     */
    private void clientSetup(FMLClientSetupEvent event) {
        LOGGER.info("Artifarts client setup complete");
        // Future: Register client-side rendering, keybinds, etc.
    }
}
