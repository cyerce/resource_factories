package net.aepherastudios.resourcefactories.block;

import net.aepherastudios.resourcefactories.ResourceFactories;
import net.aepherastudios.resourcefactories.block.custom.coal_factory.*;
import net.aepherastudios.resourcefactories.block.custom.copper_factory.*;
import net.aepherastudios.resourcefactories.block.custom.debris_factory.*;
import net.aepherastudios.resourcefactories.block.custom.diamond_factory.*;
import net.aepherastudios.resourcefactories.block.custom.emerald_factory.*;
import net.aepherastudios.resourcefactories.block.custom.gold_factory.*;
import net.aepherastudios.resourcefactories.block.custom.iron_factory.*;
import net.aepherastudios.resourcefactories.item.RFItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.TransparentBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class RFBlocks {

    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(ResourceFactories.MOD_ID);


    public static final DeferredBlock<Block> WOODEN_FACTORY_CASING = registerBlock("wooden_factory_casing",
            () -> new TransparentBlock(BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops().sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> COPPER_FACTORY_CASING = registerBlock("copper_factory_casing",
            () -> new TransparentBlock(BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops().sound(SoundType.COPPER)));
    public static final DeferredBlock<Block> IRON_FACTORY_CASING = registerBlock("iron_factory_casing",
            () -> new TransparentBlock(BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> GOLDEN_FACTORY_CASING = registerBlock("golden_factory_casing",
            () -> new TransparentBlock(BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> EMERALD_FACTORY_CASING = registerBlock("emerald_factory_casing",
            () -> new TransparentBlock(BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> DIAMOND_FACTORY_CASING = registerBlock("diamond_factory_casing",
            () -> new TransparentBlock(BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> NETHERITE_FACTORY_CASING = registerNetheriteBlock("netherite_factory_casing",
            () -> new TransparentBlock(BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops().sound(SoundType.NETHERITE_BLOCK)));

    public static final DeferredBlock<Block> WOODEN_COAL_FACTORY = registerBlock("wooden_coal_factory",
            () -> new WoodenCoalFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> COPPER_COAL_FACTORY = registerBlock("copper_coal_factory",
            () -> new CopperCoalFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.COPPER)));
    public static final DeferredBlock<Block> IRON_COAL_FACTORY = registerBlock("iron_coal_factory",
            () -> new IronCoalFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> GOLDEN_COAL_FACTORY = registerBlock("golden_coal_factory",
            () -> new GoldenCoalFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> EMERALD_COAL_FACTORY = registerBlock("emerald_coal_factory",
            () -> new EmeraldCoalFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> DIAMOND_COAL_FACTORY = registerBlock("diamond_coal_factory",
            () -> new DiamondCoalFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> NETHERITE_COAL_FACTORY = registerNetheriteBlock("netherite_coal_factory",
            () -> new NetheriteCoalFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.NETHERITE_BLOCK)));

    public static final DeferredBlock<Block> WOODEN_COPPER_FACTORY = registerBlock("wooden_copper_factory",
            () -> new WoodenCopperFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> COPPER_COPPER_FACTORY = registerBlock("copper_copper_factory",
            () -> new CopperCopperFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.COPPER)));
    public static final DeferredBlock<Block> IRON_COPPER_FACTORY = registerBlock("iron_copper_factory",
            () -> new IronCopperFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> GOLDEN_COPPER_FACTORY = registerBlock("golden_copper_factory",
            () -> new GoldenCopperFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> EMERALD_COPPER_FACTORY = registerBlock("emerald_copper_factory",
            () -> new EmeraldCopperFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> DIAMOND_COPPER_FACTORY = registerBlock("diamond_copper_factory",
            () -> new DiamondCopperFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> NETHERITE_COPPER_FACTORY = registerNetheriteBlock("netherite_copper_factory",
            () -> new NetheriteCopperFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.NETHERITE_BLOCK)));

    public static final DeferredBlock<Block> WOODEN_IRON_FACTORY = registerBlock("wooden_iron_factory",
            () -> new WoodenIronFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> COPPER_IRON_FACTORY = registerBlock("copper_iron_factory",
            () -> new CopperIronFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.COPPER)));
    public static final DeferredBlock<Block> IRON_IRON_FACTORY = registerBlock("iron_iron_factory",
            () -> new IronIronFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> GOLDEN_IRON_FACTORY = registerBlock("golden_iron_factory",
            () -> new GoldenIronFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> EMERALD_IRON_FACTORY = registerBlock("emerald_iron_factory",
            () -> new EmeraldIronFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> DIAMOND_IRON_FACTORY = registerBlock("diamond_iron_factory",
            () -> new DiamondIronFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> NETHERITE_IRON_FACTORY = registerNetheriteBlock("netherite_iron_factory",
            () -> new NetheriteIronFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.NETHERITE_BLOCK)));

    public static final DeferredBlock<Block> WOODEN_GOLD_FACTORY = registerBlock("wooden_gold_factory",
            () -> new WoodenGoldFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> COPPER_GOLD_FACTORY = registerBlock("copper_gold_factory",
            () -> new CopperGoldFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.COPPER)));
    public static final DeferredBlock<Block> IRON_GOLD_FACTORY = registerBlock("iron_gold_factory",
            () -> new IronGoldFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> GOLDEN_GOLD_FACTORY = registerBlock("golden_gold_factory",
            () -> new GoldenGoldFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> EMERALD_GOLD_FACTORY = registerBlock("emerald_gold_factory",
            () -> new EmeraldGoldFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> DIAMOND_GOLD_FACTORY = registerBlock("diamond_gold_factory",
            () -> new DiamondGoldFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> NETHERITE_GOLD_FACTORY = registerNetheriteBlock("netherite_gold_factory",
            () -> new NetheriteGoldFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.NETHERITE_BLOCK)));

    public static final DeferredBlock<Block> WOODEN_EMERALD_FACTORY = registerBlock("wooden_emerald_factory",
            () -> new WoodenEmeraldFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> COPPER_EMERALD_FACTORY = registerBlock("copper_emerald_factory",
            () -> new CopperEmeraldFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.COPPER)));
    public static final DeferredBlock<Block> IRON_EMERALD_FACTORY = registerBlock("iron_emerald_factory",
            () -> new IronEmeraldFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> GOLDEN_EMERALD_FACTORY = registerBlock("golden_emerald_factory",
            () -> new GoldenEmeraldFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> EMERALD_EMERALD_FACTORY = registerBlock("emerald_emerald_factory",
            () -> new EmeraldEmeraldFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> DIAMOND_EMERALD_FACTORY = registerBlock("diamond_emerald_factory",
            () -> new DiamondEmeraldFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> NETHERITE_EMERALD_FACTORY = registerNetheriteBlock("netherite_emerald_factory",
            () -> new NetheriteEmeraldFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.NETHERITE_BLOCK)));

    public static final DeferredBlock<Block> WOODEN_DIAMOND_FACTORY = registerBlock("wooden_diamond_factory",
            () -> new WoodenDiamondFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> COPPER_DIAMOND_FACTORY = registerBlock("copper_diamond_factory",
            () -> new CopperDiamondFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.COPPER)));
    public static final DeferredBlock<Block> IRON_DIAMOND_FACTORY = registerBlock("iron_diamond_factory",
            () -> new IronDiamondFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> GOLDEN_DIAMOND_FACTORY = registerBlock("golden_diamond_factory",
            () -> new GoldenDiamondFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> EMERALD_DIAMOND_FACTORY = registerBlock("emerald_diamond_factory",
            () -> new EmeraldDiamondFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> DIAMOND_DIAMOND_FACTORY = registerBlock("diamond_diamond_factory",
            () -> new DiamondDiamondFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> NETHERITE_DIAMOND_FACTORY = registerNetheriteBlock("netherite_diamond_factory",
            () -> new NetheriteDiamondFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.NETHERITE_BLOCK)));

    public static final DeferredBlock<Block> WOODEN_DEBRIS_FACTORY = registerBlock("wooden_debris_factory",
            () -> new WoodenDebrisFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> COPPER_DEBRIS_FACTORY = registerBlock("copper_debris_factory",
            () -> new CopperDebrisFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.COPPER)));
    public static final DeferredBlock<Block> IRON_DEBRIS_FACTORY = registerBlock("iron_debris_factory",
            () -> new IronDebrisFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> GOLDEN_DEBRIS_FACTORY = registerBlock("golden_debris_factory",
            () -> new GoldenDebrisFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> EMERALD_DEBRIS_FACTORY = registerBlock("emerald_debris_factory",
            () -> new EmeraldDebrisFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> DIAMOND_DEBRIS_FACTORY = registerBlock("diamond_debris_factory",
            () -> new DiamondDebrisFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> NETHERITE_DEBRIS_FACTORY = registerNetheriteBlock("netherite_debris_factory",
            () -> new NetheriteDebrisFactoryBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.NETHERITE_BLOCK)));


    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> DeferredBlock<T> registerNetheriteBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        registerNetheriteBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        RFItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    private static <T extends Block> void registerNetheriteBlockItem(String name, DeferredBlock<T> block) {
        RFItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties().fireResistant()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
