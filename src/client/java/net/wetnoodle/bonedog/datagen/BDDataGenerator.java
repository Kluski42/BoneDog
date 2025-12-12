package net.wetnoodle.bonedog.datagen;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.wetnoodle.bonedog.BDConstants;
import net.wetnoodle.bonedog.datagen.tag.BDBiomeTagGenerator;
import net.wetnoodle.bonedog.registry.BDRegistries;
import net.wetnoodle.bonedog.registry.BDWolfVariants;

public class BDDataGenerator implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator dataGenerator) {
        BDConstants.logWithModId("Initializing data generator for");

        final FabricDataGenerator.Pack pack = dataGenerator.createPack();
        pack.addProvider(BDBiomeTagGenerator::new);
    }

    @Override
    public void buildRegistry(RegistrySetBuilder registryBuilder) {
        BDConstants.logWithModId("Generating dynamic registries for");

        registryBuilder.add(Registries.WOLF_VARIANT, BDWolfVariants::bootstrap);
    }
}
