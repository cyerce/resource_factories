package net.aepherastudios.resourcefactories.item;

import net.aepherastudios.resourcefactories.ResourceFactories;
import net.aepherastudios.resourcefactories.block.RFBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class RFCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ResourceFactories.MOD_ID);

    public static final Supplier<CreativeModeTab> RESOURCE_FACTORIES = CREATIVE_MODE_TABS.register("resource_factories",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(RFItems.BASIC_RESOURCE_CHIP.get()))
                    .title(Component.translatable("creativetab.resourcefactories.resource_factories"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(RFItems.BASIC_RESOURCE_CHIP);
                        output.accept(RFItems.ADVANCED_RESOURCE_CHIP);
                        output.accept(RFItems.INTEGRATED_RESOURCE_CHIP);
                        output.accept(RFItems.COAL_RESOURCE_CHIP);
                        output.accept(RFItems.COPPER_RESOURCE_CHIP);
                        output.accept(RFItems.IRON_RESOURCE_CHIP);
                        output.accept(RFItems.GOLD_RESOURCE_CHIP);
                        output.accept(RFItems.EMERALD_RESOURCE_CHIP);
                        output.accept(RFItems.DIAMOND_RESOURCE_CHIP);
                        output.accept(RFItems.DEBRIS_RESOURCE_CHIP);

                        output.accept(RFBlocks.WOODEN_FACTORY_CASING);
                        output.accept(RFBlocks.COPPER_FACTORY_CASING);
                        output.accept(RFBlocks.IRON_FACTORY_CASING);
                        output.accept(RFBlocks.GOLDEN_FACTORY_CASING);
                        output.accept(RFBlocks.EMERALD_FACTORY_CASING);
                        output.accept(RFBlocks.DIAMOND_FACTORY_CASING);
                        output.accept(RFBlocks.NETHERITE_FACTORY_CASING);

                        output.accept(RFBlocks.WOODEN_COAL_FACTORY);
                        output.accept(RFBlocks.COPPER_COAL_FACTORY);
                        output.accept(RFBlocks.IRON_COAL_FACTORY);
                        output.accept(RFBlocks.GOLDEN_COAL_FACTORY);
                        output.accept(RFBlocks.EMERALD_COAL_FACTORY);
                        output.accept(RFBlocks.DIAMOND_COAL_FACTORY);
                        output.accept(RFBlocks.NETHERITE_COAL_FACTORY);

                        output.accept(RFBlocks.WOODEN_COPPER_FACTORY);
                        output.accept(RFBlocks.COPPER_COPPER_FACTORY);
                        output.accept(RFBlocks.IRON_COPPER_FACTORY);
                        output.accept(RFBlocks.GOLDEN_COPPER_FACTORY);
                        output.accept(RFBlocks.EMERALD_COPPER_FACTORY);
                        output.accept(RFBlocks.DIAMOND_COPPER_FACTORY);
                        output.accept(RFBlocks.NETHERITE_COPPER_FACTORY);

                        output.accept(RFBlocks.WOODEN_IRON_FACTORY);
                        output.accept(RFBlocks.COPPER_IRON_FACTORY);
                        output.accept(RFBlocks.IRON_IRON_FACTORY);
                        output.accept(RFBlocks.GOLDEN_IRON_FACTORY);
                        output.accept(RFBlocks.EMERALD_IRON_FACTORY);
                        output.accept(RFBlocks.DIAMOND_IRON_FACTORY);
                        output.accept(RFBlocks.NETHERITE_IRON_FACTORY);

                        output.accept(RFBlocks.WOODEN_GOLD_FACTORY);
                        output.accept(RFBlocks.COPPER_GOLD_FACTORY);
                        output.accept(RFBlocks.IRON_GOLD_FACTORY);
                        output.accept(RFBlocks.GOLDEN_GOLD_FACTORY);
                        output.accept(RFBlocks.EMERALD_GOLD_FACTORY);
                        output.accept(RFBlocks.DIAMOND_GOLD_FACTORY);
                        output.accept(RFBlocks.NETHERITE_GOLD_FACTORY);

                        output.accept(RFBlocks.WOODEN_EMERALD_FACTORY);
                        output.accept(RFBlocks.COPPER_EMERALD_FACTORY);
                        output.accept(RFBlocks.IRON_EMERALD_FACTORY);
                        output.accept(RFBlocks.GOLDEN_EMERALD_FACTORY);
                        output.accept(RFBlocks.EMERALD_EMERALD_FACTORY);
                        output.accept(RFBlocks.DIAMOND_EMERALD_FACTORY);
                        output.accept(RFBlocks.NETHERITE_EMERALD_FACTORY);

                        output.accept(RFBlocks.WOODEN_DIAMOND_FACTORY);
                        output.accept(RFBlocks.COPPER_DIAMOND_FACTORY);
                        output.accept(RFBlocks.IRON_DIAMOND_FACTORY);
                        output.accept(RFBlocks.GOLDEN_DIAMOND_FACTORY);
                        output.accept(RFBlocks.EMERALD_DIAMOND_FACTORY);
                        output.accept(RFBlocks.DIAMOND_DIAMOND_FACTORY);
                        output.accept(RFBlocks.NETHERITE_DIAMOND_FACTORY);

                        output.accept(RFBlocks.WOODEN_DEBRIS_FACTORY);
                        output.accept(RFBlocks.COPPER_DEBRIS_FACTORY);
                        output.accept(RFBlocks.IRON_DEBRIS_FACTORY);
                        output.accept(RFBlocks.GOLDEN_DEBRIS_FACTORY);
                        output.accept(RFBlocks.EMERALD_DEBRIS_FACTORY);
                        output.accept(RFBlocks.DIAMOND_DEBRIS_FACTORY);
                        output.accept(RFBlocks.NETHERITE_DEBRIS_FACTORY);


                    }).build());

    public static void register(IEventBus modEventBus){
        CREATIVE_MODE_TABS.register(modEventBus);
    }
}
