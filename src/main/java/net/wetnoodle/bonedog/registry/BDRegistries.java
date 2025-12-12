package net.wetnoodle.bonedog.registry;

import net.fabricmc.fabric.api.event.registry.DynamicRegistries;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.animal.wolf.WolfVariant;
import net.wetnoodle.bonedog.BDConstants;


public class BDRegistries {
    public static final ResourceKey<Registry<WolfVariant>> WOLF_VARIANT = ResourceKey.createRegistryKey(BDConstants.id("wolf_variant"));

    public static void initRegistry() {
        DynamicRegistries.registerSynced(WOLF_VARIANT, WolfVariant.DIRECT_CODEC, WolfVariant.NETWORK_CODEC);
    }
}
