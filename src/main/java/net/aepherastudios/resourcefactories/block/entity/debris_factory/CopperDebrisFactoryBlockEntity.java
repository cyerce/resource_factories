package net.aepherastudios.resourcefactories.block.entity.debris_factory;

import net.aepherastudios.resourcefactories.block.RFBlockEntities;
import net.aepherastudios.resourcefactories.screen.menu.debris_factory.CopperDebrisFactoryMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class CopperDebrisFactoryBlockEntity extends AbstractDebrisFactoryBlockEntity {

    public CopperDebrisFactoryBlockEntity(BlockPos pos, BlockState blockState) {
        super(RFBlockEntities.COPPER_DEBRIS_FACTORY.get(), pos, blockState);
    }

    @Override
    public int getMaxProgress() {
        return 320;
    }

    @Override
    public int getOutputCount() {
        return 1;
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int pContainerId, Inventory pPlayerInventory, Player pPlayer) {
        return new CopperDebrisFactoryMenu(pContainerId, pPlayerInventory, this, this.data);
    }
}
