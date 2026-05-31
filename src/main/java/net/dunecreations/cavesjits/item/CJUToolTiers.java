package net.dunecreations.cavesjits.item;

import net.dunecreations.cavesjits.item.util.CJUTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.SimpleTier;

public class CJUToolTiers {
    public static final Tier BRINECORE = new SimpleTier(CJUTags.Blocks.INCORRECT_FOR_BRINECORE_TOOL,
            1850, 8.5F, 4, 17, () -> Ingredient.of(CaveMineralItems.BRINECORE_SHARD)
    );
    public static final Tier TIDE_CRYSTAL = new SimpleTier(CJUTags.Blocks.INCORRECT_FOR_TIDE_CRYSTAL_TOOL,
            320, 6.5F, 6, 16, () -> Ingredient.of(CaveMineralItems.TIDE_CRYSTAL)
    );
    public static final Tier RUBY = new SimpleTier(CJUTags.Blocks.INCORRECT_FOR_RUBY_TOOL,
            899, 7.3F, 3, 29, () -> Ingredient.of(CaveMineralItems.RUBY)
    );
    public static final Tier AMETHYST = new SimpleTier(CJUTags.Blocks.INCORRECT_FOR_AMETHYST_TOOL,
            900, 7.5F, 3, 24, () -> Ingredient.of(Items.AMETHYST_SHARD)
    );
    public static final Tier EMERALD = new SimpleTier(CJUTags.Blocks.INCORRECT_FOR_EMERALD_TOOL,
            753, 7.5F, 3, 21, () -> Ingredient.of(Items.EMERALD)
    );
    public static final Tier LUMINITE = new SimpleTier(CJUTags.Blocks.INCORRECT_FOR_LUMINITE_TOOL,
            1157, 7.5F, 3, 20, () -> Ingredient.of(CaveMineralItems.LUMINITE_SHARD)
    );
    public static final Tier DARKSTEEL = new SimpleTier(CJUTags.Blocks.INCORRECT_FOR_DARKSTEEL_TOOL,
            699, 7.4F, 2, 18, () -> Ingredient.of(CaveMineralItems.DARKSTEEL_INGOT)
    );
}