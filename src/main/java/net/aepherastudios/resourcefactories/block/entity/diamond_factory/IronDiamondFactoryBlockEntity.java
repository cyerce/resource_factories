package net.aepherastudios.resourcefactories.block.entity.diamond_factory;

import net.aepherastudios.resourcefactories.block.RFBlockEntities;
import net.aepherastudios.resourcefactories.screen.menu.diamond_factory.IronDiamondFactoryMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class IronDiamondFactoryBlockEntity extends AbstractDiamondFactoryBlockEntity {

    public IronDiamondFactoryBlockEntity(BlockPos pos, BlockState blockState) {
        super(RFBlockEntities.IRON_DIAMOND_FACTORY.get(), pos, blockState);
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
        return new IronDiamondFactoryMenu(pContainerId, pPlayerInventory, this, this.data);
    }
}
