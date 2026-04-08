package net.aepherastudios.resourcefactories.block.entity.debris_factory;

import net.aepherastudios.resourcefactories.block.RFBlockEntities;
import net.aepherastudios.resourcefactories.screen.menu.debris_factory.DiamondDebrisFactoryMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class DiamondDebrisFactoryBlockEntity extends AbstractDebrisFactoryBlockEntity {

    public DiamondDebrisFactoryBlockEntity(BlockPos pos, BlockState blockState) {
        super(RFBlockEntities.DIAMOND_DEBRIS_FACTORY.get(), pos, blockState);
    }

    @Override
    public int getMaxProgress() {
        return 120;
    }

    @Override
    public int getOutputCount() {
        return 2;
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int pContainerId, Inventory pPlayerInventory, Player pPlayer) {
        return new DiamondDebrisFactoryMenu(pContainerId, pPlayerInventory, this, this.data);
    }
}
