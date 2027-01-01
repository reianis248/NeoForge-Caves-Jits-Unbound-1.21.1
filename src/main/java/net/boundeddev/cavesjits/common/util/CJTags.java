package net.boundeddev.cavesjits.common.util;

import net.boundeddev.cavesjits.CavesJits;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;

public class CJTags {
    public static class Blocks {
        public static final TagKey<Block> SAND_ORE_REPLACEABLES = createTag("sand_ore_replaceables");
        public static final TagKey<Block> MUD_ORE_REPLACEABLES = createTag("mud_ore_replaceables");


//        A Stalagmite is a Drip Stone that stays on the ground going up.
        public static final TagKey<Block> STALAGMITE = createTag("stalagmite");
//        A Stalactite is a Drip Stone that hangs from the roof/top.
        public static final TagKey<Block> STALACTITE = createTag("stalactite");
        public static final TagKey<Block> MUDDY_ORE = createTag("muddy_ore");


        public static final TagKey<Block> NEEDS_BRINECORE_TOOL = createTag("needs_brinecore_tool");
        public static final TagKey<Block> INCORRECT_FOR_BRINECORE_TOOL = createTag("incorrect_for_brinecore_tool");

        public static final TagKey<Block> NEEDS_TIDE_CRYSTAL_TOOL = createTag("needs_tide_crystal_tool");
        public static final TagKey<Block> INCORRECT_FOR_TIDE_CRYSTAL_TOOL = createTag("incorrect_for_tide_crystal_tool");

        public static final TagKey<Block> NEEDS_RUBY_TOOL = createTag("needs_ruby_tool");
        public static final TagKey<Block> INCORRECT_FOR_RUBY_TOOL = createTag("incorrect_for_ruby_tool");

        public static final TagKey<Block> NEEDS_AMETHYST_TOOL = createTag("needs_amethyst_tool");
        public static final TagKey<Block> INCORRECT_FOR_AMETHYST_TOOL = createTag("incorrect_for_amethyst_tool");

        public static final TagKey<Block> NEEDS_EMERALD_TOOL = createTag("needs_emerald_tool");
        public static final TagKey<Block> INCORRECT_FOR_EMERALD_TOOL = createTag("incorrect_for_emerald_tool");

        public static final TagKey<Block> NEEDS_DARKSTEEL_TOOL = createTag("needs_darksteel_tool");
        public static final TagKey<Block> INCORRECT_FOR_DARKSTEEL_TOOL = createTag("incorrect_for_darksteel_tool");

        public static final TagKey<Block> NEEDS_LUMINITE_TOOL = createTag("needs_luminitine_tool");
        public static final TagKey<Block> INCORRECT_FOR_LUMINITE_TOOL = createTag("incorrect_for_luminite_tool");

        public static final TagKey<Block> NEEDS_RED_OXIDE_TOOL = createTag("needs_red_oxide_tool");
        public static final TagKey<Block> INCORRECT_FOR_RED_OXIDE_TOOL = createTag("incorrect_for_red_oxide_tool");


        private static TagKey<Block> createTag(String name) {
            return BlockTags.create(ResourceLocation.fromNamespaceAndPath(CavesJits.MOD_ID, name));
        }
    }

    public static class Items {


        private static TagKey<Item> createTag(String name) {
            return ItemTags.create(ResourceLocation.fromNamespaceAndPath(CavesJits.MOD_ID, name));
        }
    }

    public static class Biomes {
        public static final TagKey<Biome> CAVE_BIOMES = createTag("cave_biomes");
        public static final TagKey<Biome> IS_MUD_CAVE = createTag("is_mud_cave");


        private static TagKey<Biome> createTag(String name) {
            return TagKey.create(net.minecraft.core.registries.Registries.BIOME, ResourceLocation.fromNamespaceAndPath(CavesJits.MOD_ID, name));
        }
    }
}
