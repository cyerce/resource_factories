package net.aepherastudios.resourcefactories.block.entity.debris_factory;

import net.aepherastudios.resourcefactories.block.RFBlockEntities;
import net.aepherastudios.resourcefactories.screen.menu.debris_factory.WoodenDebrisFactoryMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class WoodenDebrisFactoryBlockEntity extends AbstractDebrisFactoryBlockEntity {

    public WoodenDebrisFactoryBlockEntity(BlockPos pos, BlockState blockState) {
        super(RFBlockEntities.WOODEN_DEBRIS_FACTORY.get(), pos, blockState);
    }

    @Override
    public int getMaxProgress() {
        return 400;
    }

    @Override
    public int getOutputCount() {
        return 1;
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int pContainerId, Inventory pPlayerInventory, Player pPlayer) {
        return new WoodenDebrisFactoryMenu(pContainerId, pPlayerInventory, this, this.data);
    }
}
