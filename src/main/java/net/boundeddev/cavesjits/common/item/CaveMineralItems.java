package net.boundeddev.cavesjits.common.item;

import net.boundeddev.cavesjits.CavesJits;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class CaveMineralItems {
    public static final DeferredRegister.Items MINERAL = DeferredRegister.createItems(CavesJits.MOD_ID);

    public static final DeferredItem<Item> BRINECORE_SHARD = MINERAL.register("brinecore_shard",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> TIDE_CRYSTAL = MINERAL.register("tide_crystal",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RUBY = MINERAL.register("ruby",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_DARKSTEEL = MINERAL.register("raw_darksteel",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> DARKSTEEL_INGOT = MINERAL.register("darksteel_ingot",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> LUMINITE_SHARD = MINERAL.register("luminite_shard",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RED_OXIDE_CRYSTAL_SHARD = MINERAL.register("red_oxide_crystal_shard",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_LEAD = MINERAL.register("raw_lead",
            () -> new Item(new Item.Properties()));



    public static void register(IEventBus eventBus) {
        MINERAL.register(eventBus);
    }
}
