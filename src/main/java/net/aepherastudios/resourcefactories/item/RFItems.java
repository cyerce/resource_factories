package net.aepherastudios.resourcefactories.item;

import net.aepherastudios.resourcefactories.ResourceFactories;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class RFItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ResourceFactories.MOD_ID);

    public static final DeferredItem<Item> BASIC_RESOURCE_CHIP = ITEMS.register("basic_resource_chip", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ADVANCED_RESOURCE_CHIP = ITEMS.register("advanced_resource_chip", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> INTEGRATED_RESOURCE_CHIP = ITEMS.register("integrated_resource_chip", () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> COAL_RESOURCE_CHIP = ITEMS.register("coal_resource_chip", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> COPPER_RESOURCE_CHIP = ITEMS.register("copper_resource_chip", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> IRON_RESOURCE_CHIP = ITEMS.register("iron_resource_chip", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> GOLD_RESOURCE_CHIP = ITEMS.register("gold_resource_chip", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> EMERALD_RESOURCE_CHIP = ITEMS.register("emerald_resource_chip", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> DIAMOND_RESOURCE_CHIP = ITEMS.register("diamond_resource_chip", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> DEBRIS_RESOURCE_CHIP = ITEMS.register("debris_resource_chip", () -> new Item(new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
