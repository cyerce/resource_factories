package net.aepherastudios.resourcefactories.block.entity.debris_factory;

import net.aepherastudios.resourcefactories.block.RFBlockEntities;
import net.aepherastudios.resourcefactories.screen.menu.debris_factory.NetheriteDebrisFactoryMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class NetheriteDebrisFactoryBlockEntity extends AbstractDebrisFactoryBlockEntity {

    public NetheriteDebrisFactoryBlockEntity(BlockPos pos, BlockState blockState) {
        super(RFBlockEntities.NETHERITE_DEBRIS_FACTORY.get(), pos, blockState);
    }

    @Override
    public int getMaxProgress() {
        return 80;
    }

    @Override
    public int getOutputCount() {
        return 3;
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int pContainerId, Inventory pPlayerInventory, Player pPlayer) {
        return new NetheriteDebrisFactoryMenu(pContainerId, pPlayerInventory, this, this.data);
    }
}
