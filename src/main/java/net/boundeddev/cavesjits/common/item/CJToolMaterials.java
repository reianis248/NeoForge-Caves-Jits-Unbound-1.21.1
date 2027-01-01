package net.boundeddev.cavesjits.common.item;

import net.boundeddev.cavesjits.common.util.CJTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.SimpleTier;

public class CJToolMaterials {
    public static final Tier BRINECORE = new SimpleTier(CJTags.Blocks.INCORRECT_FOR_BRINECORE_TOOL,
            320, 5.35f, 1.0f, 17, () -> Ingredient.of(CaveMineralItems.BRINECORE_SHARD));
    public static final Tier TIDE_CRYSTAL = new SimpleTier(CJTags.Blocks.INCORRECT_FOR_TIDE_CRYSTAL_TOOL,
            200, 4.5f, 1.0f, 16, () -> Ingredient.of(CaveMineralItems.TIDE_CRYSTAL));
    public static final Tier RUBY = new SimpleTier(CJTags.Blocks.INCORRECT_FOR_RUBY_TOOL,
            200, 4.5f, 1.0f, 29, () -> Ingredient.of(CaveMineralItems.RUBY));
    public static final Tier AMETHYST = new SimpleTier(CJTags.Blocks.INCORRECT_FOR_AMETHYST_TOOL,
            190, 4.18f, 1.0f, 24, () -> Ingredient.of(Items.AMETHYST_SHARD));
    public static final Tier EMERALD = new SimpleTier(CJTags.Blocks.INCORRECT_FOR_EMERALD_TOOL,
            200, 4.5f, 1.0f, 21, () -> Ingredient.of(Items.EMERALD));
    public static final Tier LUMINITE = new SimpleTier(CJTags.Blocks.INCORRECT_FOR_LUMINITE_TOOL,
            380, 5.5f, 1.0f, 20, () -> Ingredient.of(CaveMineralItems.LUMINITE_SHARD));
    public static final Tier DARKSTEEL = new SimpleTier(CJTags.Blocks.INCORRECT_FOR_DARKSTEEL_TOOL,
            300, 5.12F, 1.0f, 18, () -> Ingredient.of(CaveMineralItems.DARKSTEEL_INGOT));
    public static final Tier RED_OXIDE = new SimpleTier(CJTags.Blocks.INCORRECT_FOR_RED_OXIDE_TOOL,
            360, 5.5f, 1.0f, 24, () -> Ingredient.of(CaveMineralItems.RED_OXIDE_CRYSTAL_SHARD));
}