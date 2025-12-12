package net.wetnoodle.bonedog.registry;

import net.minecraft.core.ClientAsset;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.animal.wolf.WolfVariant;
import net.minecraft.world.entity.variant.BiomeCheck;
import net.minecraft.world.entity.variant.SpawnPrioritySelectors;
import net.minecraft.world.level.biome.Biome;
import net.wetnoodle.bonedog.BDConstants;

public class BDWolfVariants {
    public static final ResourceKey<WolfVariant> SKELETON = createKey("skeleton");

    public static void init() {
        BDConstants.logWithModId("Initializing wolf variants");
    }

    private static ResourceKey<WolfVariant> createKey(String string) {
        BDConstants.logWithModId("Creating wolf variant keys");
        return ResourceKey.create(Registries.WOLF_VARIANT, BDConstants.id(string));
    }

    private static void register(BootstrapContext<WolfVariant> bootstrapContext, ResourceKey<WolfVariant> resourceKey, String name) {
        register(bootstrapContext, resourceKey, name, SpawnPrioritySelectors.EMPTY);
    }

    private static void register(BootstrapContext<WolfVariant> bootstrapContext, ResourceKey<WolfVariant> resourceKey, String name, ResourceKey<Biome> biomeKey) {
        register(bootstrapContext, resourceKey, name, highPrioBiome(HolderSet.direct(bootstrapContext.lookup(Registries.BIOME).getOrThrow(biomeKey))));
    }

    private static void register(BootstrapContext<WolfVariant> bootstrapContext, ResourceKey<WolfVariant> resourceKey, String name, TagKey<Biome> tagKey) {
        register(bootstrapContext, resourceKey, name, highPrioBiome(bootstrapContext.lookup(Registries.BIOME).getOrThrow(tagKey)));
    }

    private static SpawnPrioritySelectors highPrioBiome(HolderSet<Biome> holderSet) {
        return SpawnPrioritySelectors.single(new BiomeCheck(holderSet), 1);
    }

    private static void register(BootstrapContext<WolfVariant> bootstrapContext, ResourceKey<WolfVariant> resourceKey, String string, SpawnPrioritySelectors spawnPrioritySelectors) {
        BDConstants.logWithModId("Registering " + string);
        ResourceLocation defaultRL = BDConstants.id("entity/wolf/" + string);
        ResourceLocation tameRL = BDConstants.id("entity/wolf/" + string + "_tame");
        ResourceLocation angryRL = BDConstants.id("entity/wolf/" + string + "_angry");
        Holder.Reference<WolfVariant> wolfVariantReference = bootstrapContext.register(resourceKey, new WolfVariant(
                new WolfVariant.AssetInfo(
                        new ClientAsset.ResourceTexture(defaultRL),
                        new ClientAsset.ResourceTexture(tameRL),
                        new ClientAsset.ResourceTexture(angryRL)
                ), spawnPrioritySelectors));
        BDConstants.log(wolfVariantReference.toString());
    }

    public static void bootstrap(BootstrapContext<WolfVariant> bootstrapContext) {
        BDConstants.log("Initializing doggies");
        register(bootstrapContext, SKELETON, "wolf_skeleton", BDTags.BiomeTags.SPAWNS_SKELETON_WOLF);
    }
}
