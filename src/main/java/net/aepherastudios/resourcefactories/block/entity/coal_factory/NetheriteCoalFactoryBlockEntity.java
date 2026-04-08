package net.aepherastudios.resourcefactories.block.entity.coal_factory;

import net.aepherastudios.resourcefactories.block.RFBlockEntities;
import net.aepherastudios.resourcefactories.screen.menu.coal_factory.NetheriteCoalFactoryMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class NetheriteCoalFactoryBlockEntity extends AbstractCoalFactoryBlockEntity {

    public NetheriteCoalFactoryBlockEntity(BlockPos pos, BlockState blockState) {
        super(RFBlockEntities.NETHERITE_COAL_FACTORY.get(), pos, blockState);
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
        return new NetheriteCoalFactoryMenu(pContainerId, pPlayerInventory, this, this.data);
    }
}
