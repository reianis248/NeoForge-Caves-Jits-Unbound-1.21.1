package net.boundeddev.cavesjits.common.data.provider.lang;

import net.boundeddev.cavesjits.CavesJits;
import net.boundeddev.cavesjits.common.item.CJCreativeModeTabs;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

import static net.boundeddev.cavesjits.common.item.CaveMineralItems.*;
import static net.boundeddev.cavesjits.common.item.CJTools.*;
import static net.boundeddev.cavesjits.common.block.registries.CaveMineralBlocks.*;

public class CJEnglishLanguageProvider extends LanguageProvider {
    public CJEnglishLanguageProvider(PackOutput output, String locale) {
        super(output, CavesJits.MOD_ID, "en_us");
    }

    @Override protected void addTranslations() {
        add("biome.cavesjits.brinecore_ales", "Brinecore Ales");
        add("biome.cavesjits.mud_caves", "Mud Caves");
        add("biome.cavesjits.red_oxide_caves", "Red Oxide Caves");

        add("itemGroup.cavesjits", "Caves & Jits");

        add(BRINECORE_SHARD.get(), "Brinecore Shard");
        add(TIDE_CRYSTAL.get(), "Brinecore Shard");
        add(RUBY.get(), "Ruby");
        add(RAW_DARKSTEEL.get(), "Raw Darksteel");
        add(DARKSTEEL_INGOT.get(), "Darksteel Ingot");
        add(LUMINITE_SHARD.get(), "Luminite Shard");
        add(RED_OXIDE_CRYSTAL_SHARD.get(), "Red Oxide Crystal Shard");

        add(BRINECORE.get(), "Brinecore");
        add(TIDE_CRYSTAL_ORE.get(), "Tide Crystal Ore");
        add(RUBY_ORE.get(), "Ruby Ore");
        add(MUDDY_DARKSTEEL_ORE.get(), "Muddy Darksteel Ore");
        add(MUDDY_LUMINITE_ORE.get(), "Muddy Luminite Ore");
        add(BURIED_LUMINITE_ORE.get(), "Buried Luminite Ore");
        add(RED_OXIDE_CRYSTAL_BLOCK.get(), "Red Oxide Crystal Block");

        add(TIDE_CRYSTAL_SWORD.get(), "Tide Crystal Sword");
        add(TIDE_CRYSTAL_AXE.get(), "Tide Crystal Axe");
        add(TIDE_CRYSTAL_PICKAXE.get(), "Tide Crystal Pickaxe");
        add(TIDE_CRYSTAL_SHOVEL.get(), "Tide Crystal Shovel");
        add(TIDE_CRYSTAL_HOE.get(), "Tide Crystal Hoe");

        add(DARKSTEEL_SWORD.get(), "Darksteel Sword");
        add(DARKSTEEL_AXE.get(), "Darksteel Axe");
        add(DARKSTEEL_PICKAXE.get(), "Darksteel Pickaxe");
        add(DARKSTEEL_SHOVEL.get(), "Darksteel Shovel");
        add(DARKSTEEL_HOE.get(), "Darksteel Hoe");

        add(EMERALD_SWORD.get(), "Emerald Sword");
        add(EMERALD_AXE.get(), "Emerald Axe");
        add(EMERALD_PICKAXE.get(), "Emerald Pickaxe");
        add(EMERALD_SHOVEL.get(), "Emerald Shovel");
        add(EMERALD_HOE.get(), "Emerald Hoe");

        add(AMETHYST_SWORD.get(), "Amethyst Sword");
        add(AMETHYST_AXE.get(), "Amethyst Axe");
        add(AMETHYST_PICKAXE.get(), "Amethyst Pickaxe");
        add(AMETHYST_SHOVEL.get(), "Amethyst Shovel");
        add(AMETHYST_HOE.get(), "Amethyst Hoe");

        add(RUBY_SWORD.get(), "Ruby Sword");
        add(RUBY_AXE.get(), "Ruby Axe");
        add(RUBY_PICKAXE.get(), "Ruby Pickaxe");
        add(RUBY_SHOVEL.get(), "Ruby Shovel");
        add(RUBY_HOE.get(), "Ruby Hoe");

        add(LUMINITE_SWORD.get(), "Luminite Sword");
        add(LUMINITE_AXE.get(), "Luminite Axe");
        add(LUMINITE_PICKAXE.get(), "Luminite Pickaxe");
        add(LUMINITE_SHOVEL.get(), "Luminite Shovel");
        add(LUMINITE_HOE.get(), "Luminite Hoe");

        add(BRINECORE_SWORD.get(), "Brinecore Sword");
        add(BRINECORE_AXE.get(), "Brinecore Axe");
        add(BRINECORE_PICKAXE.get(), "Brinecore Pickaxe");
        add(BRINECORE_SHOVEL.get(), "Brinecore Shovel");
        add(BRINECORE_HOE.get(), "Brinecore Hoe");

        add(RED_OXIDE_SWORD.get(), "Red Oxide Sword");
        add(RED_OXIDE_AXE.get(), "Red Oxide Axe");
        add(RED_OXIDE_PICKAXE.get(), "Red Oxide Pickaxe");
        add(RED_OXIDE_SHOVEL.get(), "Red Oxide Shovel");
        add(RED_OXIDE_HOE.get(), "Red Oxide Hoe");
    }
}
