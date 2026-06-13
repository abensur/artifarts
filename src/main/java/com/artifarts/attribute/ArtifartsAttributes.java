package com.artifarts.attribute;

import com.artifarts.Artifarts;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * The Flatulence attribute — self-contained replica of the Artifacts
 * attribute of the same role. Default 0; cushions add a per-item modifier
 * when equipped in the Curios "seat" slot. FartHandler reads the resolved
 * value as the sneak-fart chance.
 */
public class ArtifartsAttributes {
    public static final DeferredRegister<Attribute> ATTRIBUTES =
        DeferredRegister.create(Registries.ATTRIBUTE, Artifarts.MOD_ID);

    public static final Holder<Attribute> FLATULENCE = ATTRIBUTES.register(
        "flatulence",
        () -> new RangedAttribute("attribute.name.artifarts.flatulence", 0.0, 0.0, 1.0).setSyncable(true));
}
