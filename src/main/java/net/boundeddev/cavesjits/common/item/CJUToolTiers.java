package net.boundeddev.cavesjits.common.item;

import net.boundeddev.cavesjits.common.item.util.CJUTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.SimpleTier;

public class CJUToolTiers {
    public static final Tier BRINECORE = new SimpleTier(CJUTags.Blocks.INCORRECT_FOR_BRINECORE_TOOL,
            1850, 6.5f, 3.5f, 17, () -> Ingredient.of(CaveMineralItems.BRINECORE_SHARD));
    public static final Tier TIDE_CRYSTAL = new SimpleTier(CJUTags.Blocks.INCORRECT_FOR_TIDE_CRYSTAL_TOOL,
            320, 4.5f, 2.3f, 16, () -> Ingredient.of(CaveMineralItems.TIDE_CRYSTAL));
    public static final Tier RUBY = new SimpleTier(CJUTags.Blocks.INCORRECT_FOR_RUBY_TOOL,
            899, 5.3f, 2.5f, 29, () -> Ingredient.of(CaveMineralItems.RUBY));
    public static final Tier AMETHYST = new SimpleTier(CJUTags.Blocks.INCORRECT_FOR_AMETHYST_TOOL,
            900, 5.5f, 2.8f, 24, () -> Ingredient.of(Items.AMETHYST_SHARD));
    public static final Tier EMERALD = new SimpleTier(CJUTags.Blocks.INCORRECT_FOR_EMERALD_TOOL,
            753, 5.5f, 2.8f, 21, () -> Ingredient.of(Items.EMERALD));
    public static final Tier LUMINITE = new SimpleTier(CJUTags.Blocks.INCORRECT_FOR_LUMINITE_TOOL,
            1157, 5.5f, 2.8f, 20, () -> Ingredient.of(CaveMineralItems.LUMINITE_SHARD));
    public static final Tier DARKSTEEL = new SimpleTier(CJUTags.Blocks.INCORRECT_FOR_DARKSTEEL_TOOL,
            699, 5.4F, 3, 18, () -> Ingredient.of(CaveMineralItems.DARKSTEEL_INGOT));
    public static final Tier RED_OXIDE = new SimpleTier(CJUTags.Blocks.INCORRECT_FOR_RED_OXIDE_TOOL,
            1200, 5.0f, 2.9f, 24, () -> Ingredient.of(CaveMineralItems.RED_OXIDE_CRYSTAL_SHARD));
}