package net.aepherastudios.resourcefactories.block.entity.gold_factory;

import net.aepherastudios.resourcefactories.block.RFBlockEntities;
import net.aepherastudios.resourcefactories.screen.menu.gold_factory.NetheriteGoldFactoryMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class NetheriteGoldFactoryBlockEntity extends AbstractGoldFactoryBlockEntity {

    public NetheriteGoldFactoryBlockEntity(BlockPos pos, BlockState blockState) {
        super(RFBlockEntities.NETHERITE_GOLD_FACTORY.get(), pos, blockState);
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
        return new NetheriteGoldFactoryMenu(pContainerId, pPlayerInventory, this, this.data);
    }
}
