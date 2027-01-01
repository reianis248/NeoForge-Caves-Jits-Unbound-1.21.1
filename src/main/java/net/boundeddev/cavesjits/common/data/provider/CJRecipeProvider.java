package net.boundeddev.cavesjits.common.data.provider;

import net.boundeddev.cavesjits.common.block.registries.CaveMineralBlocks;
import net.boundeddev.cavesjits.common.item.CaveMineralItems;
import net.boundeddev.cavesjits.common.item.CJTools;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class CJRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public CJRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        List<ItemLike> BRINECORE_SMELTABLES = List.of(CaveMineralBlocks.BRINECORE);
        List<ItemLike> TIDE_CRYSTAL_SMELTABLES = List.of(CaveMineralBlocks.TIDE_CRYSTAL_ORE);
        List<ItemLike> RUBY_SMELTABLES = List.of(CaveMineralBlocks.RUBY_ORE);
        List<ItemLike> LUMINITE_SMELTABLES = List.of(CaveMineralBlocks.BURIED_LUMINITE_ORE);
        List<ItemLike> DARKSTEEL_SMELTABLES = List.of(CaveMineralItems.RAW_DARKSTEEL,
                CaveMineralBlocks.MUDDY_DARKSTEEL_ORE);

// Examples;
//        oreSmelting(recipeOutput, EXAMPLE_SMELTABLES, RecipeCategory.MISC, CaveMineralItems.EXAMPLE_ITEM.get(),
//                0.25f, 200, "example_item");

//        oreBlasting(recipeOutput, EXAMPLE_SMELTABLES, RecipeCategory.MISC, CaveMineralItems.EXAMPLE_ITEM.get(),
//                0.25f, 100, "example_item");

//        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, CJUTools.EXAMPLE_SWORD.get())
//                .pattern(" E ")
//                .pattern(" E ")
//                .pattern(" S ")
//                .define('E', CaveMineralItems.EXAMPLE_ITEM.get())
//                .define('S', Items.STICK)
//                .unlockedBy("has_example_item", has(CaveMineralItems.EXAMPLE_ITEM)).save(recipeOutput);


// TYPE 2
//        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, CJUTools.EXAMPLE_SWORD.get())
//                .pattern(" E ")
//                .pattern(" E ")
//                .pattern(" S ")
//                .define('E', CaveMineralItems.EXAMPLE_ITEM.get())
//                .define('S', Items.STICK)
//                .unlockedBy("has_example_item", has(CaveMineralItems.BRINECORE_SHARD)).save(recipeOutput, "example_file_name");

//        USE THE `.save(recipeOutput, "example_file_name")` TO GET A CUSTOM FILE NAME!


// Brinecore
        oreSmelting(recipeOutput, BRINECORE_SMELTABLES, RecipeCategory.MISC, CaveMineralItems.BRINECORE_SHARD.get(),
                0.25f, 200, "brinecore");
        oreBlasting(recipeOutput, BRINECORE_SMELTABLES, RecipeCategory.MISC, CaveMineralItems.BRINECORE_SHARD.get(),
                0.25f, 100, "brinecore");

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, CJTools.BRINECORE_SWORD.get())
                .pattern(" B ")
                .pattern(" B ")
                .pattern(" S ")
                .define('B', CaveMineralItems.BRINECORE_SHARD.get())
                .define('S', Items.STICK)
                .unlockedBy("has_brinecore_shard", has(CaveMineralItems.BRINECORE_SHARD)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, CJTools.BRINECORE_AXE.get())
                .pattern("BB ")
                .pattern("BS ")
                .pattern(" S ")
                .define('B', CaveMineralItems.BRINECORE_SHARD.get())
                .define('S', Items.STICK)
                .unlockedBy("has_brinecore_shard", has(CaveMineralItems.BRINECORE_SHARD)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, CJTools.BRINECORE_PICKAXE.get())
                .pattern("BBB")
                .pattern(" S ")
                .pattern(" S ")
                .define('B', CaveMineralItems.BRINECORE_SHARD.get())
                .define('S', Items.STICK)
                .unlockedBy("has_brinecore_shard", has(CaveMineralItems.BRINECORE_SHARD)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, CJTools.BRINECORE_SHOVEL.get())
                .pattern(" B ")
                .pattern(" S ")
                .pattern(" S ")
                .define('B', CaveMineralItems.BRINECORE_SHARD.get())
                .define('S', Items.STICK)
                .unlockedBy("has_brinecore_shard", has(CaveMineralItems.BRINECORE_SHARD)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, CJTools.BRINECORE_HOE.get())
                .pattern("BB ")
                .pattern(" S ")
                .pattern(" S ")
                .define('B', CaveMineralItems.BRINECORE_SHARD.get())
                .define('S', Items.STICK)
                .unlockedBy("has_brinecore_shard", has(CaveMineralItems.BRINECORE_SHARD)).save(recipeOutput);

// Tide Crystal
        oreSmelting(recipeOutput, TIDE_CRYSTAL_SMELTABLES, RecipeCategory.MISC, CaveMineralItems.TIDE_CRYSTAL.get(),
                0.25f, 200, "tide_crystal");
        oreBlasting(recipeOutput, TIDE_CRYSTAL_SMELTABLES, RecipeCategory.MISC, CaveMineralItems.TIDE_CRYSTAL.get(),
                0.25f, 100, "tide_crystal");

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, CJTools.TIDE_CRYSTAL_SWORD.get())
                .pattern(" T ")
                .pattern(" T ")
                .pattern(" S ")
                .define('T', CaveMineralItems.TIDE_CRYSTAL.get())
                .define('S', Items.STICK)
                .unlockedBy("has_tide_crystal", has(CaveMineralItems.TIDE_CRYSTAL)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, CJTools.TIDE_CRYSTAL_AXE.get())
                .pattern("TT ")
                .pattern("TS ")
                .pattern(" S ")
                .define('T', CaveMineralItems.TIDE_CRYSTAL.get())
                .define('S', Items.STICK)
                .unlockedBy("has_tide_crystal", has(CaveMineralItems.TIDE_CRYSTAL)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, CJTools.TIDE_CRYSTAL_PICKAXE.get())
                .pattern("TTT")
                .pattern(" S ")
                .pattern(" S ")
                .define('T', CaveMineralItems.TIDE_CRYSTAL.get())
                .define('S', Items.STICK)
                .unlockedBy("has_tide_crystal", has(CaveMineralItems.TIDE_CRYSTAL)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, CJTools.TIDE_CRYSTAL_SHOVEL.get())
                .pattern(" T ")
                .pattern(" S ")
                .pattern(" S ")
                .define('T', CaveMineralItems.TIDE_CRYSTAL.get())
                .define('S', Items.STICK)
                .unlockedBy("has_tide_crystal", has(CaveMineralItems.TIDE_CRYSTAL)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, CJTools.TIDE_CRYSTAL_HOE.get())
                .pattern("TT ")
                .pattern(" S ")
                .pattern(" S ")
                .define('T', CaveMineralItems.TIDE_CRYSTAL.get())
                .define('S', Items.STICK)
                .unlockedBy("has_tide_crystal", has(CaveMineralItems.TIDE_CRYSTAL)).save(recipeOutput);

// Ruby
        oreSmelting(recipeOutput, RUBY_SMELTABLES, RecipeCategory.MISC, CaveMineralItems.RUBY.get(),
                0.25f, 200, "ruby");

        oreBlasting(recipeOutput, RUBY_SMELTABLES, RecipeCategory.MISC, CaveMineralItems.RUBY.get(),
                0.25f, 100, "ruby");

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, CJTools.RUBY_SWORD.get())
                .pattern(" R ")
                .pattern(" R ")
                .pattern(" S ")
                .define('R', CaveMineralItems.RUBY.get())
                .define('S', Items.STICK)
                .unlockedBy("has_ruby", has(CaveMineralItems.RUBY)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, CJTools.RUBY_AXE.get())
                .pattern("RR ")
                .pattern("RS ")
                .pattern(" S ")
                .define('R', CaveMineralItems.RUBY.get())
                .define('S', Items.STICK)
                .unlockedBy("has_ruby", has(CaveMineralItems.RUBY)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, CJTools.RUBY_PICKAXE.get())
                .pattern("RRR")
                .pattern(" S ")
                .pattern(" S ")
                .define('R', CaveMineralItems.RUBY.get())
                .define('S', Items.STICK)
                .unlockedBy("has_ruby", has(CaveMineralItems.RUBY)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, CJTools.RUBY_SHOVEL.get())
                .pattern(" R ")
                .pattern(" S ")
                .pattern(" S ")
                .define('R', CaveMineralItems.RUBY.get())
                .define('S', Items.STICK)
                .unlockedBy("has_ruby", has(CaveMineralItems.RUBY)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, CJTools.RUBY_HOE.get())
                .pattern("RR ")
                .pattern(" S ")
                .pattern(" S ")
                .define('R', CaveMineralItems.RUBY.get())
                .define('S', Items.STICK)
                .unlockedBy("has_ruby", has(CaveMineralItems.RUBY)).save(recipeOutput);

// Amethyst
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, CJTools.AMETHYST_SWORD.get())
                .pattern(" A ")
                .pattern(" A ")
                .pattern(" S ")
                .define('A', Items.AMETHYST_SHARD)
                .define('S', Items.STICK)
                .unlockedBy("has_amethyst_shard", has(Items.AMETHYST_SHARD)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, CJTools.AMETHYST_AXE.get())
                .pattern("AA ")
                .pattern("AS ")
                .pattern(" S ")
                .define('A', Items.AMETHYST_SHARD)
                .define('S', Items.STICK)
                .unlockedBy("has_amethyst_shard", has(Items.AMETHYST_SHARD)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, CJTools.AMETHYST_PICKAXE.get())
                .pattern("AAA")
                .pattern(" S ")
                .pattern(" S ")
                .define('A', Items.AMETHYST_SHARD)
                .define('S', Items.STICK)
                .unlockedBy("has_amethyst_shard", has(Items.AMETHYST_SHARD)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, CJTools.AMETHYST_SHOVEL.get())
                .pattern(" A ")
                .pattern(" S ")
                .pattern(" S ")
                .define('A', Items.AMETHYST_SHARD)
                .define('S', Items.STICK)
                .unlockedBy("has_amethyst_shard", has(Items.AMETHYST_SHARD)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, CJTools.AMETHYST_HOE.get())
                .pattern("AA ")
                .pattern(" S ")
                .pattern(" S ")
                .define('A', Items.AMETHYST_SHARD)
                .define('S', Items.STICK)
                .unlockedBy("has_amethyst_shard", has(Items.AMETHYST_SHARD)).save(recipeOutput);

// Emerald
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, CJTools.EMERALD_SWORD.get())
                .pattern(" E ")
                .pattern(" E ")
                .pattern(" S ")
                .define('E', Items.EMERALD)
                .define('S', Items.STICK)
                .unlockedBy("has_emerald", has(Items.EMERALD)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, CJTools.EMERALD_AXE.get())
                .pattern("EE ")
                .pattern("ES ")
                .pattern(" S ")
                .define('E', Items.EMERALD)
                .define('S', Items.STICK)
                .unlockedBy("has_emerald", has(Items.EMERALD)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, CJTools.EMERALD_PICKAXE.get())
                .pattern("EEE")
                .pattern(" S ")
                .pattern(" S ")
                .define('E', Items.EMERALD)
                .define('S', Items.STICK)
                .unlockedBy("has_emerald", has(Items.EMERALD)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, CJTools.EMERALD_SHOVEL.get())
                .pattern(" E ")
                .pattern(" S ")
                .pattern(" S ")
                .define('E', Items.EMERALD)
                .define('S', Items.STICK)
                .unlockedBy("has_emerald", has(Items.EMERALD)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, CJTools.EMERALD_HOE.get())
                .pattern("EE ")
                .pattern(" S ")
                .pattern(" S ")
                .define('E', Items.EMERALD)
                .define('S', Items.STICK)
                .unlockedBy("has_emerald", has(Items.EMERALD)).save(recipeOutput);

// Luminite
        oreSmelting(recipeOutput, LUMINITE_SMELTABLES, RecipeCategory.MISC, CaveMineralItems.LUMINITE_SHARD.get(),
                0.25f, 200, "luminite_shard");

        oreBlasting(recipeOutput, LUMINITE_SMELTABLES, RecipeCategory.MISC, CaveMineralItems.LUMINITE_SHARD.get(),
                0.25f, 100, "luminite_shard");

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, CJTools.LUMINITE_SWORD.get())
                .pattern(" L ")
                .pattern(" L ")
                .pattern(" S ")
                .define('L', CaveMineralItems.LUMINITE_SHARD.get())
                .define('S', Items.STICK)
                .unlockedBy("has_luminite_shard", has(CaveMineralItems.LUMINITE_SHARD)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, CJTools.LUMINITE_AXE.get())
                .pattern("LL ")
                .pattern("LS ")
                .pattern(" S ")
                .define('L', CaveMineralItems.LUMINITE_SHARD.get())
                .define('S', Items.STICK)
                .unlockedBy("has_luminite_shard", has(CaveMineralItems.LUMINITE_SHARD)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, CJTools.LUMINITE_PICKAXE.get())
                .pattern("LLL")
                .pattern(" S ")
                .pattern(" S ")
                .define('L', CaveMineralItems.LUMINITE_SHARD.get())
                .define('S', Items.STICK)
                .unlockedBy("has_luminite_shard", has(CaveMineralItems.LUMINITE_SHARD)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, CJTools.LUMINITE_SHOVEL.get())
                .pattern(" L ")
                .pattern(" S ")
                .pattern(" S ")
                .define('L', CaveMineralItems.LUMINITE_SHARD.get())
                .define('S', Items.STICK)
                .unlockedBy("has_luminite_shard", has(CaveMineralItems.LUMINITE_SHARD)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, CJTools.LUMINITE_HOE.get())
                .pattern("LL ")
                .pattern(" S ")
                .pattern(" S ")
                .define('L', CaveMineralItems.LUMINITE_SHARD.get())
                .define('S', Items.STICK)
                .unlockedBy("has_luminite_shard", has(CaveMineralItems.LUMINITE_SHARD)).save(recipeOutput);

// Darksteel
        oreSmelting(recipeOutput, DARKSTEEL_SMELTABLES, RecipeCategory.MISC, CaveMineralItems.DARKSTEEL_INGOT.get(),
                0.25f, 200, "darksteel_ingot");

        oreBlasting(recipeOutput, DARKSTEEL_SMELTABLES, RecipeCategory.MISC, CaveMineralItems.DARKSTEEL_INGOT.get(),
                0.25f, 100, "darksteel_ingot");

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, CJTools.DARKSTEEL_SWORD.get())
                .pattern(" D ")
                .pattern(" D ")
                .pattern(" S ")
                .define('D', CaveMineralItems.DARKSTEEL_INGOT.get())
                .define('S', Items.STICK)
                .unlockedBy("has_darksteel_ingot", has(CaveMineralItems.DARKSTEEL_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, CJTools.DARKSTEEL_AXE.get())
                .pattern("DD ")
                .pattern("DS ")
                .pattern(" S ")
                .define('D', CaveMineralItems.DARKSTEEL_INGOT.get())
                .define('S', Items.STICK)
                .unlockedBy("has_darksteel_ingot", has(CaveMineralItems.DARKSTEEL_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, CJTools.DARKSTEEL_PICKAXE.get())
                .pattern("DDD")
                .pattern(" S ")
                .pattern(" S ")
                .define('D', CaveMineralItems.DARKSTEEL_INGOT.get())
                .define('S', Items.STICK)
                .unlockedBy("has_darksteel_ingot", has(CaveMineralItems.DARKSTEEL_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, CJTools.DARKSTEEL_SHOVEL.get())
                .pattern(" D ")
                .pattern(" S ")
                .pattern(" S ")
                .define('D', CaveMineralItems.DARKSTEEL_INGOT.get())
                .define('S', Items.STICK)
                .unlockedBy("has_darksteel_ingot", has(CaveMineralItems.DARKSTEEL_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, CJTools.DARKSTEEL_HOE.get())
                .pattern("DD ")
                .pattern(" S ")
                .pattern(" S ")
                .define('D', CaveMineralItems.DARKSTEEL_INGOT.get())
                .define('S', Items.STICK)
                .unlockedBy("has_darksteel_ingot", has(CaveMineralItems.DARKSTEEL_INGOT)).save(recipeOutput);

// Red Oxide
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, CJTools.RED_OXIDE_SWORD.get())
                .pattern(" R ")
                .pattern(" R ")
                .pattern(" S ")
                .define('R', CaveMineralItems.RED_OXIDE_CRYSTAL_SHARD.get())
                .define('S', Items.STICK)
                .unlockedBy("has_red_oxide_crystal_shard", has(CaveMineralItems.RED_OXIDE_CRYSTAL_SHARD)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, CJTools.RED_OXIDE_AXE.get())
                .pattern("RR ")
                .pattern("RS ")
                .pattern(" S ")
                .define('R', CaveMineralItems.RED_OXIDE_CRYSTAL_SHARD.get())
                .define('S', Items.STICK)
                .unlockedBy("has_red_oxide_crystal_shard", has(CaveMineralItems.RED_OXIDE_CRYSTAL_SHARD)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, CJTools.RED_OXIDE_PICKAXE.get())
                .pattern("RRR")
                .pattern(" S ")
                .pattern(" S ")
                .define('R', CaveMineralItems.RED_OXIDE_CRYSTAL_SHARD.get())
                .define('S', Items.STICK)
                .unlockedBy("has_red_oxide_crystal_shard", has(CaveMineralItems.RED_OXIDE_CRYSTAL_SHARD)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, CJTools.RED_OXIDE_SHOVEL.get())
                .pattern(" R ")
                .pattern(" S ")
                .pattern(" S ")
                .define('R', CaveMineralItems.RED_OXIDE_CRYSTAL_SHARD.get())
                .define('S', Items.STICK)
                .unlockedBy("has_red_oxide_crystal_shard", has(CaveMineralItems.RED_OXIDE_CRYSTAL_SHARD)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, CJTools.RED_OXIDE_HOE.get())
                .pattern("RR ")
                .pattern(" S ")
                .pattern(" S ")
                .define('R', CaveMineralItems.RED_OXIDE_CRYSTAL_SHARD.get())
                .define('S', Items.STICK)
                .unlockedBy("has_red_oxide_crystal_shard", has(CaveMineralItems.RED_OXIDE_CRYSTAL_SHARD)).save(recipeOutput);
    }

// "Recipe to my Namespace" Helper Method (IF NEEDED)
//    protected static void oreSmelting(RecipeOutput recipeOutput, List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult,
//                                      float pExperience, int pCookingTIme, String pGroup) {
//        oreCooking(recipeOutput, RecipeSerializer.SMELTING_RECIPE, SmeltingRecipe::new, pIngredients, pCategory, pResult,
//                pExperience, pCookingTIme, pGroup, "_from_smelting");
//    }
//
//    protected static void oreBlasting(RecipeOutput recipeOutput, List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult,
//                                      float pExperience, int pCookingTime, String pGroup) {
//        oreCooking(recipeOutput, RecipeSerializer.BLASTING_RECIPE, BlastingRecipe::new, pIngredients, pCategory, pResult,
//                pExperience, pCookingTime, pGroup, "_from_blasting");
//    }
//
//    protected static <T extends AbstractCookingRecipe> void oreCooking(RecipeOutput recipeOutput, RecipeSerializer<T> pCookingSerializer, AbstractCookingRecipe.Factory<T> factory,
//                                                                       List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult, float pExperience, int pCookingTime, String pGroup, String pRecipeName) {
//        for (ItemLike itemlike : pIngredients) {
//            SimpleCookingRecipeBuilder.generic(Ingredient.of(itemlike), pCategory, pResult, pExperience, pCookingTime, pCookingSerializer, factory).group(pGroup).unlockedBy(getHasName(itemlike), has(itemlike))
//                    .save(recipeOutput, CavesJitsUnbound.MOD_ID + ":" + getItemName(pResult) + pRecipeName + "_" + getItemName(itemlike));
//        }
}
