package net.wetnoodle.bonedog.datagen.tag;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.wetnoodle.bonedog.registry.BDTags;

import java.util.concurrent.CompletableFuture;

public class BDBiomeTagGenerator extends FabricTagProvider<Biome> {
    public BDBiomeTagGenerator(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, Registries.BIOME, registries);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        this.builder(BDTags.BiomeTags.SPAWNS_SKELETON_WOLF)
                .add(Biomes.SOUL_SAND_VALLEY);
    }
}
