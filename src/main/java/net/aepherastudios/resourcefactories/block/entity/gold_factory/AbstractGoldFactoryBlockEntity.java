package net.aepherastudios.resourcefactories.block.entity.gold_factory;

import net.aepherastudios.resourcefactories.block.entity.AbstractItemProductionFactoryBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public abstract class AbstractGoldFactoryBlockEntity extends AbstractItemProductionFactoryBlockEntity {
    public AbstractGoldFactoryBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState blockState) {
        super(type, pos, blockState);
    }

    @Override
    public Item getOutputItem() {
        return Blocks.GOLD_ORE.asItem();
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("container.resourcefactories.gold_factory");
    }
}
