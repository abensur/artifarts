package com.artifarts.event;

import com.artifarts.attribute.ArtifartsAttributes;
import net.minecraft.world.entity.EntityType;
import net.neoforged.neoforge.event.entity.EntityAttributeModificationEvent;

/**
 * Attaches the Flatulence attribute to players. Default value is 0;
 * equipped cushions contribute their modifier via Curios. Registered on
 * the mod event bus from the Artifarts constructor.
 */
public class AttributeHandler {

    public static void onAttributeModification(EntityAttributeModificationEvent event) {
        event.add(EntityType.PLAYER, ArtifartsAttributes.FLATULENCE);
    }
}
