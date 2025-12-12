package net.wetnoodle.bonedog.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.wetnoodle.bonedog.BDConstants;
import org.jetbrains.annotations.NotNull;

public class BDTags {
    public static class BiomeTags {
        public static final TagKey<Biome> SPAWNS_SKELETON_WOLF = bind("wolf/spawns_skeleton_wolf");

        @NotNull
        private static TagKey<Biome> bind(@NotNull String path) {
            return TagKey.create(Registries.BIOME, BDConstants.id(path));
        }
    }
}
