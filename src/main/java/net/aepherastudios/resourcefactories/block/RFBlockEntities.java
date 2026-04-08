package net.aepherastudios.resourcefactories.block;

import net.aepherastudios.resourcefactories.ResourceFactories;
import net.aepherastudios.resourcefactories.block.entity.coal_factory.*;
import net.aepherastudios.resourcefactories.block.entity.copper_factory.*;
import net.aepherastudios.resourcefactories.block.entity.debris_factory.*;
import net.aepherastudios.resourcefactories.block.entity.diamond_factory.*;
import net.aepherastudios.resourcefactories.block.entity.emerald_factory.*;
import net.aepherastudios.resourcefactories.block.entity.gold_factory.*;
import net.aepherastudios.resourcefactories.block.entity.iron_factory.*;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class RFBlockEntities {

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, ResourceFactories.MOD_ID);



    public static final Supplier<BlockEntityType<WoodenCoalFactoryBlockEntity>> WOODEN_COAL_FACTORY =
            BLOCK_ENTITIES.register("wooden_coal_factory", () -> BlockEntityType.Builder.of(
                    WoodenCoalFactoryBlockEntity::new, RFBlocks.WOODEN_COAL_FACTORY.get()).build(null));

    public static final Supplier<BlockEntityType<CopperCoalFactoryBlockEntity>> COPPER_COAL_FACTORY =
            BLOCK_ENTITIES.register("copper_coal_factory", () -> BlockEntityType.Builder.of(
                    CopperCoalFactoryBlockEntity::new, RFBlocks.COPPER_COAL_FACTORY.get()).build(null));

    public static final Supplier<BlockEntityType<IronCoalFactoryBlockEntity>> IRON_COAL_FACTORY =
            BLOCK_ENTITIES.register("iron_coal_factory", () -> BlockEntityType.Builder.of(
                    IronCoalFactoryBlockEntity::new, RFBlocks.IRON_COAL_FACTORY.get()).build(null));

    public static final Supplier<BlockEntityType<GoldenCoalFactoryBlockEntity>> GOLDEN_COAL_FACTORY =
            BLOCK_ENTITIES.register("golden_coal_factory", () -> BlockEntityType.Builder.of(
                    GoldenCoalFactoryBlockEntity::new, RFBlocks.GOLDEN_COAL_FACTORY.get()).build(null));

    public static final Supplier<BlockEntityType<EmeraldCoalFactoryBlockEntity>> EMERALD_COAL_FACTORY =
            BLOCK_ENTITIES.register("emerald_coal_factory", () -> BlockEntityType.Builder.of(
                    EmeraldCoalFactoryBlockEntity::new, RFBlocks.EMERALD_COAL_FACTORY.get()).build(null));

    public static final Supplier<BlockEntityType<DiamondCoalFactoryBlockEntity>> DIAMOND_COAL_FACTORY =
            BLOCK_ENTITIES.register("diamond_coal_factory", () -> BlockEntityType.Builder.of(
                    DiamondCoalFactoryBlockEntity::new, RFBlocks.DIAMOND_COAL_FACTORY.get()).build(null));

    public static final Supplier<BlockEntityType<NetheriteCoalFactoryBlockEntity>> NETHERITE_COAL_FACTORY =
            BLOCK_ENTITIES.register("netherite_coal_factory", () -> BlockEntityType.Builder.of(
                    NetheriteCoalFactoryBlockEntity::new, RFBlocks.NETHERITE_COAL_FACTORY.get()).build(null));



    public static final Supplier<BlockEntityType<WoodenCopperFactoryBlockEntity>> WOODEN_COPPER_FACTORY =
            BLOCK_ENTITIES.register("wooden_copper_factory", () -> BlockEntityType.Builder.of(
                    WoodenCopperFactoryBlockEntity::new, RFBlocks.WOODEN_COPPER_FACTORY.get()).build(null));

    public static final Supplier<BlockEntityType<CopperCopperFactoryBlockEntity>> COPPER_COPPER_FACTORY =
            BLOCK_ENTITIES.register("copper_copper_factory", () -> BlockEntityType.Builder.of(
                    CopperCopperFactoryBlockEntity::new, RFBlocks.COPPER_COPPER_FACTORY.get()).build(null));

    public static final Supplier<BlockEntityType<IronCopperFactoryBlockEntity>> IRON_COPPER_FACTORY =
            BLOCK_ENTITIES.register("iron_copper_factory", () -> BlockEntityType.Builder.of(
                    IronCopperFactoryBlockEntity::new, RFBlocks.IRON_COPPER_FACTORY.get()).build(null));

    public static final Supplier<BlockEntityType<GoldenCopperFactoryBlockEntity>> GOLDEN_COPPER_FACTORY =
            BLOCK_ENTITIES.register("golden_copper_factory", () -> BlockEntityType.Builder.of(
                    GoldenCopperFactoryBlockEntity::new, RFBlocks.GOLDEN_COPPER_FACTORY.get()).build(null));

    public static final Supplier<BlockEntityType<EmeraldCopperFactoryBlockEntity>> EMERALD_COPPER_FACTORY =
            BLOCK_ENTITIES.register("emerald_copper_factory", () -> BlockEntityType.Builder.of(
                    EmeraldCopperFactoryBlockEntity::new, RFBlocks.EMERALD_COPPER_FACTORY.get()).build(null));

    public static final Supplier<BlockEntityType<DiamondCopperFactoryBlockEntity>> DIAMOND_COPPER_FACTORY =
            BLOCK_ENTITIES.register("diamond_copper_factory", () -> BlockEntityType.Builder.of(
                    DiamondCopperFactoryBlockEntity::new, RFBlocks.DIAMOND_COPPER_FACTORY.get()).build(null));

    public static final Supplier<BlockEntityType<NetheriteCopperFactoryBlockEntity>> NETHERITE_COPPER_FACTORY =
            BLOCK_ENTITIES.register("netherite_copper_factory", () -> BlockEntityType.Builder.of(
                    NetheriteCopperFactoryBlockEntity::new, RFBlocks.NETHERITE_COPPER_FACTORY.get()).build(null));



    public static final Supplier<BlockEntityType<WoodenIronFactoryBlockEntity>> WOODEN_IRON_FACTORY =
            BLOCK_ENTITIES.register("wooden_iron_factory", () -> BlockEntityType.Builder.of(
                    WoodenIronFactoryBlockEntity::new, RFBlocks.WOODEN_IRON_FACTORY.get()).build(null));

    public static final Supplier<BlockEntityType<CopperIronFactoryBlockEntity>> COPPER_IRON_FACTORY =
            BLOCK_ENTITIES.register("copper_iron_factory", () -> BlockEntityType.Builder.of(
                    CopperIronFactoryBlockEntity::new, RFBlocks.COPPER_IRON_FACTORY.get()).build(null));

    public static final Supplier<BlockEntityType<IronIronFactoryBlockEntity>> IRON_IRON_FACTORY =
            BLOCK_ENTITIES.register("iron_iron_factory", () -> BlockEntityType.Builder.of(
                    IronIronFactoryBlockEntity::new, RFBlocks.IRON_IRON_FACTORY.get()).build(null));

    public static final Supplier<BlockEntityType<GoldenIronFactoryBlockEntity>> GOLDEN_IRON_FACTORY =
            BLOCK_ENTITIES.register("golden_iron_factory", () -> BlockEntityType.Builder.of(
                    GoldenIronFactoryBlockEntity::new, RFBlocks.GOLDEN_IRON_FACTORY.get()).build(null));

    public static final Supplier<BlockEntityType<EmeraldIronFactoryBlockEntity>> EMERALD_IRON_FACTORY =
            BLOCK_ENTITIES.register("emerald_iron_factory", () -> BlockEntityType.Builder.of(
                    EmeraldIronFactoryBlockEntity::new, RFBlocks.EMERALD_IRON_FACTORY.get()).build(null));

    public static final Supplier<BlockEntityType<DiamondIronFactoryBlockEntity>> DIAMOND_IRON_FACTORY =
            BLOCK_ENTITIES.register("diamond_iron_factory", () -> BlockEntityType.Builder.of(
                    DiamondIronFactoryBlockEntity::new, RFBlocks.DIAMOND_IRON_FACTORY.get()).build(null));

    public static final Supplier<BlockEntityType<NetheriteIronFactoryBlockEntity>> NETHERITE_IRON_FACTORY =
            BLOCK_ENTITIES.register("netherite_iron_factory", () -> BlockEntityType.Builder.of(
                    NetheriteIronFactoryBlockEntity::new, RFBlocks.NETHERITE_IRON_FACTORY.get()).build(null));



    public static final Supplier<BlockEntityType<WoodenGoldFactoryBlockEntity>> WOODEN_GOLD_FACTORY =
            BLOCK_ENTITIES.register("wooden_gold_factory", () -> BlockEntityType.Builder.of(
                    WoodenGoldFactoryBlockEntity::new, RFBlocks.WOODEN_GOLD_FACTORY.get()).build(null));

    public static final Supplier<BlockEntityType<CopperGoldFactoryBlockEntity>> COPPER_GOLD_FACTORY =
            BLOCK_ENTITIES.register("copper_gold_factory", () -> BlockEntityType.Builder.of(
                    CopperGoldFactoryBlockEntity::new, RFBlocks.COPPER_GOLD_FACTORY.get()).build(null));

    public static final Supplier<BlockEntityType<IronGoldFactoryBlockEntity>> IRON_GOLD_FACTORY =
            BLOCK_ENTITIES.register("iron_gold_factory", () -> BlockEntityType.Builder.of(
                    IronGoldFactoryBlockEntity::new, RFBlocks.IRON_GOLD_FACTORY.get()).build(null));

    public static final Supplier<BlockEntityType<GoldenGoldFactoryBlockEntity>> GOLDEN_GOLD_FACTORY =
            BLOCK_ENTITIES.register("golden_gold_factory", () -> BlockEntityType.Builder.of(
                    GoldenGoldFactoryBlockEntity::new, RFBlocks.GOLDEN_GOLD_FACTORY.get()).build(null));

    public static final Supplier<BlockEntityType<EmeraldGoldFactoryBlockEntity>> EMERALD_GOLD_FACTORY =
            BLOCK_ENTITIES.register("emerald_gold_factory", () -> BlockEntityType.Builder.of(
                    EmeraldGoldFactoryBlockEntity::new, RFBlocks.EMERALD_GOLD_FACTORY.get()).build(null));

    public static final Supplier<BlockEntityType<DiamondGoldFactoryBlockEntity>> DIAMOND_GOLD_FACTORY =
            BLOCK_ENTITIES.register("diamond_gold_factory", () -> BlockEntityType.Builder.of(
                    DiamondGoldFactoryBlockEntity::new, RFBlocks.DIAMOND_GOLD_FACTORY.get()).build(null));

    public static final Supplier<BlockEntityType<NetheriteGoldFactoryBlockEntity>> NETHERITE_GOLD_FACTORY =
            BLOCK_ENTITIES.register("netherite_gold_factory", () -> BlockEntityType.Builder.of(
                    NetheriteGoldFactoryBlockEntity::new, RFBlocks.NETHERITE_GOLD_FACTORY.get()).build(null));



    public static final Supplier<BlockEntityType<WoodenEmeraldFactoryBlockEntity>> WOODEN_EMERALD_FACTORY =
            BLOCK_ENTITIES.register("wooden_emerald_factory", () -> BlockEntityType.Builder.of(
                    WoodenEmeraldFactoryBlockEntity::new, RFBlocks.WOODEN_EMERALD_FACTORY.get()).build(null));

    public static final Supplier<BlockEntityType<CopperEmeraldFactoryBlockEntity>> COPPER_EMERALD_FACTORY =
            BLOCK_ENTITIES.register("copper_emerald_factory", () -> BlockEntityType.Builder.of(
                    CopperEmeraldFactoryBlockEntity::new, RFBlocks.COPPER_EMERALD_FACTORY.get()).build(null));

    public static final Supplier<BlockEntityType<IronEmeraldFactoryBlockEntity>> IRON_EMERALD_FACTORY =
            BLOCK_ENTITIES.register("iron_emerald_factory", () -> BlockEntityType.Builder.of(
                    IronEmeraldFactoryBlockEntity::new, RFBlocks.IRON_EMERALD_FACTORY.get()).build(null));

    public static final Supplier<BlockEntityType<GoldenEmeraldFactoryBlockEntity>> GOLDEN_EMERALD_FACTORY =
            BLOCK_ENTITIES.register("golden_emerald_factory", () -> BlockEntityType.Builder.of(
                    GoldenEmeraldFactoryBlockEntity::new, RFBlocks.GOLDEN_EMERALD_FACTORY.get()).build(null));

    public static final Supplier<BlockEntityType<EmeraldEmeraldFactoryBlockEntity>> EMERALD_EMERALD_FACTORY =
            BLOCK_ENTITIES.register("emerald_emerald_factory", () -> BlockEntityType.Builder.of(
                    EmeraldEmeraldFactoryBlockEntity::new, RFBlocks.EMERALD_EMERALD_FACTORY.get()).build(null));

    public static final Supplier<BlockEntityType<DiamondEmeraldFactoryBlockEntity>> DIAMOND_EMERALD_FACTORY =
            BLOCK_ENTITIES.register("diamond_emerald_factory", () -> BlockEntityType.Builder.of(
                    DiamondEmeraldFactoryBlockEntity::new, RFBlocks.DIAMOND_EMERALD_FACTORY.get()).build(null));

    public static final Supplier<BlockEntityType<NetheriteEmeraldFactoryBlockEntity>> NETHERITE_EMERALD_FACTORY =
            BLOCK_ENTITIES.register("netherite_emerald_factory", () -> BlockEntityType.Builder.of(
                    NetheriteEmeraldFactoryBlockEntity::new, RFBlocks.NETHERITE_EMERALD_FACTORY.get()).build(null));



    public static final Supplier<BlockEntityType<WoodenDiamondFactoryBlockEntity>> WOODEN_DIAMOND_FACTORY =
            BLOCK_ENTITIES.register("wooden_diamond_factory", () -> BlockEntityType.Builder.of(
                    WoodenDiamondFactoryBlockEntity::new, RFBlocks.WOODEN_DIAMOND_FACTORY.get()).build(null));

    public static final Supplier<BlockEntityType<CopperDiamondFactoryBlockEntity>> COPPER_DIAMOND_FACTORY =
            BLOCK_ENTITIES.register("copper_diamond_factory", () -> BlockEntityType.Builder.of(
                    CopperDiamondFactoryBlockEntity::new, RFBlocks.COPPER_DIAMOND_FACTORY.get()).build(null));

    public static final Supplier<BlockEntityType<IronDiamondFactoryBlockEntity>> IRON_DIAMOND_FACTORY =
            BLOCK_ENTITIES.register("iron_diamond_factory", () -> BlockEntityType.Builder.of(
                    IronDiamondFactoryBlockEntity::new, RFBlocks.IRON_DIAMOND_FACTORY.get()).build(null));

    public static final Supplier<BlockEntityType<GoldenDiamondFactoryBlockEntity>> GOLDEN_DIAMOND_FACTORY =
            BLOCK_ENTITIES.register("golden_diamond_factory", () -> BlockEntityType.Builder.of(
                    GoldenDiamondFactoryBlockEntity::new, RFBlocks.GOLDEN_DIAMOND_FACTORY.get()).build(null));

    public static final Supplier<BlockEntityType<EmeraldDiamondFactoryBlockEntity>> EMERALD_DIAMOND_FACTORY =
            BLOCK_ENTITIES.register("emerald_diamond_factory", () -> BlockEntityType.Builder.of(
                    EmeraldDiamondFactoryBlockEntity::new, RFBlocks.EMERALD_DIAMOND_FACTORY.get()).build(null));

    public static final Supplier<BlockEntityType<DiamondDiamondFactoryBlockEntity>> DIAMOND_DIAMOND_FACTORY =
            BLOCK_ENTITIES.register("diamond_diamond_factory", () -> BlockEntityType.Builder.of(
                    DiamondDiamondFactoryBlockEntity::new, RFBlocks.DIAMOND_DIAMOND_FACTORY.get()).build(null));

    public static final Supplier<BlockEntityType<NetheriteDiamondFactoryBlockEntity>> NETHERITE_DIAMOND_FACTORY =
            BLOCK_ENTITIES.register("netherite_diamond_factory", () -> BlockEntityType.Builder.of(
                    NetheriteDiamondFactoryBlockEntity::new, RFBlocks.NETHERITE_DIAMOND_FACTORY.get()).build(null));



    public static final Supplier<BlockEntityType<WoodenDebrisFactoryBlockEntity>> WOODEN_DEBRIS_FACTORY =
            BLOCK_ENTITIES.register("wooden_debris_factory", () -> BlockEntityType.Builder.of(
                    WoodenDebrisFactoryBlockEntity::new, RFBlocks.WOODEN_DEBRIS_FACTORY.get()).build(null));

    public static final Supplier<BlockEntityType<CopperDebrisFactoryBlockEntity>> COPPER_DEBRIS_FACTORY =
            BLOCK_ENTITIES.register("copper_debris_factory", () -> BlockEntityType.Builder.of(
                    CopperDebrisFactoryBlockEntity::new, RFBlocks.COPPER_DEBRIS_FACTORY.get()).build(null));

    public static final Supplier<BlockEntityType<IronDebrisFactoryBlockEntity>> IRON_DEBRIS_FACTORY =
            BLOCK_ENTITIES.register("iron_debris_factory", () -> BlockEntityType.Builder.of(
                    IronDebrisFactoryBlockEntity::new, RFBlocks.IRON_DEBRIS_FACTORY.get()).build(null));

    public static final Supplier<BlockEntityType<GoldenDebrisFactoryBlockEntity>> GOLDEN_DEBRIS_FACTORY =
            BLOCK_ENTITIES.register("golden_debris_factory", () -> BlockEntityType.Builder.of(
                    GoldenDebrisFactoryBlockEntity::new, RFBlocks.GOLDEN_DEBRIS_FACTORY.get()).build(null));

    public static final Supplier<BlockEntityType<EmeraldDebrisFactoryBlockEntity>> EMERALD_DEBRIS_FACTORY =
            BLOCK_ENTITIES.register("emerald_debris_factory", () -> BlockEntityType.Builder.of(
                    EmeraldDebrisFactoryBlockEntity::new, RFBlocks.EMERALD_DEBRIS_FACTORY.get()).build(null));

    public static final Supplier<BlockEntityType<DiamondDebrisFactoryBlockEntity>> DIAMOND_DEBRIS_FACTORY =
            BLOCK_ENTITIES.register("diamond_debris_factory", () -> BlockEntityType.Builder.of(
                    DiamondDebrisFactoryBlockEntity::new, RFBlocks.DIAMOND_DEBRIS_FACTORY.get()).build(null));

    public static final Supplier<BlockEntityType<NetheriteDebrisFactoryBlockEntity>> NETHERITE_DEBRIS_FACTORY =
            BLOCK_ENTITIES.register("netherite_debris_factory", () -> BlockEntityType.Builder.of(
                    NetheriteDebrisFactoryBlockEntity::new, RFBlocks.NETHERITE_DEBRIS_FACTORY.get()).build(null));



    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }

}
