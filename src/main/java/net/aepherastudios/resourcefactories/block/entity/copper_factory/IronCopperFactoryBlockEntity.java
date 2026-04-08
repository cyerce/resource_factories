package net.aepherastudios.resourcefactories.block.entity.copper_factory;

import net.aepherastudios.resourcefactories.block.RFBlockEntities;
import net.aepherastudios.resourcefactories.screen.menu.copper_factory.IronCopperFactoryMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class IronCopperFactoryBlockEntity extends AbstractCopperFactoryBlockEntity {

    public IronCopperFactoryBlockEntity(BlockPos pos, BlockState blockState) {
        super(RFBlockEntities.IRON_COPPER_FACTORY.get(), pos, blockState);
    }

    @Override
    public int getMaxProgress() {
        return 240;
    }

    @Override
    public int getOutputCount() {
        return 1;
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int pContainerId, Inventory pPlayerInventory, Player pPlayer) {
        return new IronCopperFactoryMenu(pContainerId, pPlayerInventory, this, this.data);
    }
}
