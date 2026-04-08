package net.aepherastudios.resourcefactories.event;

import net.aepherastudios.resourcefactories.ResourceFactories;
import net.aepherastudios.resourcefactories.block.RFBlockEntities;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

@EventBusSubscriber(modid = ResourceFactories.MOD_ID)
public class RFEvents {

    @SubscribeEvent
    public static void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.WOODEN_COAL_FACTORY.get(), (be, side) -> be.itemHandler);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.COPPER_COAL_FACTORY.get(), (be, side) -> be.itemHandler);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.IRON_COAL_FACTORY.get(), (be, side) -> be.itemHandler);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.GOLDEN_COAL_FACTORY.get(), (be, side) -> be.itemHandler);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.EMERALD_COAL_FACTORY.get(), (be, side) -> be.itemHandler);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.DIAMOND_COAL_FACTORY.get(), (be, side) -> be.itemHandler);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.NETHERITE_COAL_FACTORY.get(), (be, side) -> be.itemHandler);

        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.WOODEN_COPPER_FACTORY.get(), (be, side) -> be.itemHandler);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.COPPER_COPPER_FACTORY.get(), (be, side) -> be.itemHandler);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.IRON_COPPER_FACTORY.get(), (be, side) -> be.itemHandler);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.GOLDEN_COPPER_FACTORY.get(), (be, side) -> be.itemHandler);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.EMERALD_COPPER_FACTORY.get(), (be, side) -> be.itemHandler);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.DIAMOND_COPPER_FACTORY.get(), (be, side) -> be.itemHandler);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.NETHERITE_COPPER_FACTORY.get(), (be, side) -> be.itemHandler);

        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.WOODEN_IRON_FACTORY.get(), (be, side) -> be.itemHandler);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.COPPER_IRON_FACTORY.get(), (be, side) -> be.itemHandler);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.IRON_IRON_FACTORY.get(), (be, side) -> be.itemHandler);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.GOLDEN_IRON_FACTORY.get(), (be, side) -> be.itemHandler);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.EMERALD_IRON_FACTORY.get(), (be, side) -> be.itemHandler);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.DIAMOND_IRON_FACTORY.get(), (be, side) -> be.itemHandler);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.NETHERITE_IRON_FACTORY.get(), (be, side) -> be.itemHandler);

        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.WOODEN_GOLD_FACTORY.get(), (be, side) -> be.itemHandler);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.COPPER_GOLD_FACTORY.get(), (be, side) -> be.itemHandler);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.IRON_GOLD_FACTORY.get(), (be, side) -> be.itemHandler);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.GOLDEN_GOLD_FACTORY.get(), (be, side) -> be.itemHandler);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.EMERALD_GOLD_FACTORY.get(), (be, side) -> be.itemHandler);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.DIAMOND_GOLD_FACTORY.get(), (be, side) -> be.itemHandler);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.NETHERITE_GOLD_FACTORY.get(), (be, side) -> be.itemHandler);

        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.WOODEN_EMERALD_FACTORY.get(), (be, side) -> be.itemHandler);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.COPPER_EMERALD_FACTORY.get(), (be, side) -> be.itemHandler);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.IRON_EMERALD_FACTORY.get(), (be, side) -> be.itemHandler);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.GOLDEN_EMERALD_FACTORY.get(), (be, side) -> be.itemHandler);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.EMERALD_EMERALD_FACTORY.get(), (be, side) -> be.itemHandler);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.DIAMOND_EMERALD_FACTORY.get(), (be, side) -> be.itemHandler);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.NETHERITE_EMERALD_FACTORY.get(), (be, side) -> be.itemHandler);

        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.WOODEN_DIAMOND_FACTORY.get(), (be, side) -> be.itemHandler);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.COPPER_DIAMOND_FACTORY.get(), (be, side) -> be.itemHandler);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.IRON_DIAMOND_FACTORY.get(), (be, side) -> be.itemHandler);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.GOLDEN_DIAMOND_FACTORY.get(), (be, side) -> be.itemHandler);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.EMERALD_DIAMOND_FACTORY.get(), (be, side) -> be.itemHandler);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.DIAMOND_DIAMOND_FACTORY.get(), (be, side) -> be.itemHandler);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.NETHERITE_DIAMOND_FACTORY.get(), (be, side) -> be.itemHandler);

        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.WOODEN_DEBRIS_FACTORY.get(), (be, side) -> be.itemHandler);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.COPPER_DEBRIS_FACTORY.get(), (be, side) -> be.itemHandler);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.IRON_DEBRIS_FACTORY.get(), (be, side) -> be.itemHandler);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.GOLDEN_DEBRIS_FACTORY.get(), (be, side) -> be.itemHandler);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.EMERALD_DEBRIS_FACTORY.get(), (be, side) -> be.itemHandler);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.DIAMOND_DEBRIS_FACTORY.get(), (be, side) -> be.itemHandler);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, RFBlockEntities.NETHERITE_DEBRIS_FACTORY.get(), (be, side) -> be.itemHandler);


    }
}
