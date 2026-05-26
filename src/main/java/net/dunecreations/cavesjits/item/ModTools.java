package net.dunecreations.cavesjits.item;

import net.dunecreations.cavesjits.CavesJitsUnbound;
import net.minecraft.world.item.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModTools {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(CavesJitsUnbound.MOD_ID);

// Brinecore
    public static final DeferredItem<SwordItem> BRINECORE_SWORD = ITEMS.register("brinecore_sword",
            () -> new SwordItem(ModToolTiers.BRINECORE, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ModToolTiers.BRINECORE, 8, 1.6f))));
    public static final DeferredItem<AxeItem> BRINECORE_AXE = ITEMS.register("brinecore_axe",
            () -> new AxeItem(ModToolTiers.BRINECORE, new Item.Properties()
                    .attributes(AxeItem.createAttributes(ModToolTiers.BRINECORE, 10F, 0.95f))));
    public static final DeferredItem<PickaxeItem> BRINECORE_PICKAXE = ITEMS.register("brinecore_pickaxe",
            () -> new PickaxeItem(ModToolTiers.BRINECORE, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(ModToolTiers.BRINECORE, 6F, 1.2f))));
    public static final DeferredItem<ShovelItem> BRINECORE_SHOVEL = ITEMS.register("brinecore_shovel",
            () -> new ShovelItem(ModToolTiers.BRINECORE, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(ModToolTiers.BRINECORE, 6F, 1.1f))));
    public static final DeferredItem<HoeItem> BRINECORE_HOE = ITEMS.register("brinecore_hoe",
            () -> new HoeItem(ModToolTiers.BRINECORE, new Item.Properties()
                    .attributes(HoeItem.createAttributes(ModToolTiers.BRINECORE, 1F, 4.3f))));

// Tide Crystal
    public static final DeferredItem<SwordItem> TIDE_CRYSTAL_SWORD = ITEMS.register("tide_crystal_sword",
            () -> new SwordItem(ModToolTiers.TIDE_CRYSTAL, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ModToolTiers.TIDE_CRYSTAL, 6, 1.7f))));
    public static final DeferredItem<AxeItem> TIDE_CRYSTAL_AXE = ITEMS.register("tide_crystal_axe",
            () -> new AxeItem(ModToolTiers.TIDE_CRYSTAL, new Item.Properties()
                    .attributes(AxeItem.createAttributes(ModToolTiers.TIDE_CRYSTAL, 8F, 1f))));
    public static final DeferredItem<PickaxeItem> TIDE_CRYSTAL_PICKAXE = ITEMS.register("tide_crystal_pickaxe",
            () -> new PickaxeItem(ModToolTiers.TIDE_CRYSTAL, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(ModToolTiers.TIDE_CRYSTAL, 5F, 1.3f))));
    public static final DeferredItem<ShovelItem> TIDE_CRYSTAL_SHOVEL = ITEMS.register("tide_crystal_shovel",
            () -> new ShovelItem(ModToolTiers.TIDE_CRYSTAL, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(ModToolTiers.TIDE_CRYSTAL, 5F, 1.1f))));
    public static final DeferredItem<HoeItem> TIDE_CRYSTAL_HOE = ITEMS.register("tide_crystal_hoe",
            () -> new HoeItem(ModToolTiers.TIDE_CRYSTAL, new Item.Properties()
                    .attributes(HoeItem.createAttributes(ModToolTiers.TIDE_CRYSTAL, 1F, 4.2f))));

// Ruby
    public static final DeferredItem<SwordItem> RUBY_SWORD = ITEMS.register("ruby_sword",
            () -> new SwordItem(ModToolTiers.RUBY, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ModToolTiers.RUBY, 7, 1.6f))));
    public static final DeferredItem<AxeItem> RUBY_AXE = ITEMS.register("ruby_axe",
            () -> new AxeItem(ModToolTiers.RUBY, new Item.Properties()
                    .attributes(AxeItem.createAttributes(ModToolTiers.RUBY, 9F, 1f))));
    public static final DeferredItem<PickaxeItem> RUBY_PICKAXE = ITEMS.register("ruby_pickaxe",
            () -> new PickaxeItem(ModToolTiers.RUBY, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(ModToolTiers.RUBY, 5F, 1.2f))));
    public static final DeferredItem<ShovelItem> RUBY_SHOVEL = ITEMS.register("ruby_shovel",
            () -> new ShovelItem(ModToolTiers.RUBY, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(ModToolTiers.RUBY, 5F, 1.1f))));
    public static final DeferredItem<HoeItem> RUBY_HOE = ITEMS.register("ruby_hoe",
            () -> new HoeItem(ModToolTiers.RUBY, new Item.Properties()
                    .attributes(HoeItem.createAttributes(ModToolTiers.RUBY, 0F, 4f))));

// Amethyst
    public static final DeferredItem<SwordItem> AMETHYST_SWORD = ITEMS.register("amethyst_sword",
            () -> new SwordItem(ModToolTiers.AMETHYST, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ModToolTiers.AMETHYST, 7, 1.8f))));
    public static final DeferredItem<AxeItem> AMETHYST_AXE = ITEMS.register("amethyst_axe",
            () -> new AxeItem(ModToolTiers.AMETHYST, new Item.Properties()
                    .attributes(AxeItem.createAttributes(ModToolTiers.AMETHYST, 8F, 1.05f))));
    public static final DeferredItem<PickaxeItem> AMETHYST_PICKAXE = ITEMS.register("amethyst_pickaxe",
            () -> new PickaxeItem(ModToolTiers.AMETHYST, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(ModToolTiers.AMETHYST, 5F, 1.3f))));
    public static final DeferredItem<ShovelItem> AMETHYST_SHOVEL = ITEMS.register("amethyst_shovel",
            () -> new ShovelItem(ModToolTiers.AMETHYST, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(ModToolTiers.AMETHYST, 5F, 1.15f))));
    public static final DeferredItem<HoeItem> AMETHYST_HOE = ITEMS.register("amethyst_hoe",
            () -> new HoeItem(ModToolTiers.AMETHYST, new Item.Properties()
                    .attributes(HoeItem.createAttributes(ModToolTiers.AMETHYST, 0F, 4.5f))));

// Emerald
    public static final DeferredItem<SwordItem> EMERALD_SWORD = ITEMS.register("emerald_sword",
            () -> new SwordItem(ModToolTiers.EMERALD, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ModToolTiers.EMERALD, 7, 1.6f))));
    public static final DeferredItem<AxeItem> EMERALD_AXE = ITEMS.register("emerald_axe",
            () -> new AxeItem(ModToolTiers.EMERALD, new Item.Properties()
                    .attributes(AxeItem.createAttributes(ModToolTiers.EMERALD, 9F, 1f))));
    public static final DeferredItem<PickaxeItem> EMERALD_PICKAXE = ITEMS.register("emerald_pickaxe",
            () -> new PickaxeItem(ModToolTiers.EMERALD, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(ModToolTiers.EMERALD, 5F, 1.2f))));
    public static final DeferredItem<ShovelItem> EMERALD_SHOVEL = ITEMS.register("emerald_shovel",
            () -> new ShovelItem(ModToolTiers.EMERALD, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(ModToolTiers.EMERALD, 5F, 1.1f))));
    public static final DeferredItem<HoeItem> EMERALD_HOE = ITEMS.register("emerald_hoe",
            () -> new HoeItem(ModToolTiers.EMERALD, new Item.Properties()
                    .attributes(HoeItem.createAttributes(ModToolTiers.EMERALD, 0F, 4f))));

// Luminite
    public static final DeferredItem<SwordItem> LUMINITE_SWORD = ITEMS.register("luminite_sword",
            () -> new SwordItem(ModToolTiers.LUMINITE, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ModToolTiers.LUMINITE, 8, 1.6f))));
    public static final DeferredItem<AxeItem> LUMINITE_AXE = ITEMS.register("luminite_axe",
            () -> new AxeItem(ModToolTiers.LUMINITE, new Item.Properties()
                    .attributes(AxeItem.createAttributes(ModToolTiers.LUMINITE, 10F, 1f))));
    public static final DeferredItem<PickaxeItem> LUMINITE_PICKAXE = ITEMS.register("luminite_pickaxe",
            () -> new PickaxeItem(ModToolTiers.LUMINITE, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(ModToolTiers.LUMINITE, 6F, 1.2f))));
    public static final DeferredItem<ShovelItem> LUMINITE_SHOVEL = ITEMS.register("luminite_shovel",
            () -> new ShovelItem(ModToolTiers.LUMINITE, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(ModToolTiers.LUMINITE, 6F, 1.1f))));
    public static final DeferredItem<HoeItem> LUMINITE_HOE = ITEMS.register("luminite_hoe",
            () -> new HoeItem(ModToolTiers.LUMINITE, new Item.Properties()
                    .attributes(HoeItem.createAttributes(ModToolTiers.LUMINITE, 1F, 4f))));

// Darksteel
    public static final DeferredItem<SwordItem> DARKSTEEL_SWORD = ITEMS.register("darksteel_sword",
            () -> new SwordItem(ModToolTiers.DARKSTEEL, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ModToolTiers.DARKSTEEL, 6, 1.6f))));
    public static final DeferredItem<AxeItem> DARKSTEEL_AXE = ITEMS.register("darksteel_axe",
            () -> new AxeItem(ModToolTiers.DARKSTEEL, new Item.Properties()
                    .attributes(AxeItem.createAttributes(ModToolTiers.DARKSTEEL, 8F, 1f))));
    public static final DeferredItem<PickaxeItem> DARKSTEEL_PICKAXE = ITEMS.register("darksteel_pickaxe",
            () -> new PickaxeItem(ModToolTiers.DARKSTEEL, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(ModToolTiers.DARKSTEEL, 4F, 1.2f))));
    public static final DeferredItem<ShovelItem> DARKSTEEL_SHOVEL = ITEMS.register("darksteel_shovel",
            () -> new ShovelItem(ModToolTiers.DARKSTEEL, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(ModToolTiers.DARKSTEEL, 4F, 1.1f))));
    public static final DeferredItem<HoeItem> DARKSTEEL_HOE = ITEMS.register("darksteel_hoe",
            () -> new HoeItem(ModToolTiers.DARKSTEEL, new Item.Properties()
                    .attributes(HoeItem.createAttributes(ModToolTiers.DARKSTEEL, 0F, 4f))));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
