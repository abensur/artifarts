package com.artifarts;

import com.artifarts.attribute.ArtifartsAttributes;
import com.artifarts.event.AttributeHandler;
import com.artifarts.item.ArtifactsItems;
import com.artifarts.sound.ArtifartsSounds;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Artifarts mod main class.
 *
 * Registers items, sound events, and the Artifarts creative tab.
 * The Curios "seat" slot itself is data-driven: see
 * data/artifarts/curios/slots/seat.json and data/curios/tags/item/seat.json.
 */
@Mod(Artifarts.MOD_ID)
public class Artifarts {
    public static final String MOD_ID = "artifarts";
    private static final Logger LOGGER = LoggerFactory.getLogger(Artifarts.class);

    public static final DeferredRegister<CreativeModeTab> TABS =
        DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> ARTIFARTS_TAB =
        TABS.register("artifarts", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.artifarts"))
            .icon(() -> ArtifactsItems.ALLTHEFARTIUM_CUSHION.get().getDefaultInstance())
            .displayItems((parameters, output) -> {
                output.accept(ArtifactsItems.WET_CUSHION.get());
                output.accept(ArtifactsItems.NINJA_CUSHION.get());
                output.accept(ArtifactsItems.SQUEAKY_CUSHION.get());
                output.accept(ArtifactsItems.THUNDER_CUSHION.get());
                output.accept(ArtifactsItems.SMG_CUSHION.get());
                output.accept(ArtifactsItems.TRUMPET_CUSHION.get());
                output.accept(ArtifactsItems.ALARM_CUSHION.get());
                output.accept(ArtifactsItems.BOOTY_CUSHION.get());
                output.accept(ArtifactsItems.ALLTHEFARTIUM_CUSHION.get());
            })
            .build());

    public Artifarts(ModContainer modContainer, IEventBus modEventBus) {
        LOGGER.info("Artifarts mod initializing...");

        ArtifactsItems.ITEMS.register(modEventBus);
        ArtifartsSounds.SOUNDS.register(modEventBus);
        ArtifartsAttributes.ATTRIBUTES.register(modEventBus);
        TABS.register(modEventBus);

        modEventBus.addListener(AttributeHandler::onAttributeModification);
    }
}
