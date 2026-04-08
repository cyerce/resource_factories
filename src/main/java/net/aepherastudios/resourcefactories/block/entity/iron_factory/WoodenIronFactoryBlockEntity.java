package net.aepherastudios.resourcefactories.block.entity.iron_factory;

import net.aepherastudios.resourcefactories.block.RFBlockEntities;
import net.aepherastudios.resourcefactories.screen.menu.iron_factory.WoodenIronFactoryMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class WoodenIronFactoryBlockEntity extends AbstractIronFactoryBlockEntity {

    public WoodenIronFactoryBlockEntity(BlockPos pos, BlockState blockState) {
        super(RFBlockEntities.WOODEN_IRON_FACTORY.get(), pos, blockState);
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
        return new WoodenIronFactoryMenu(pContainerId, pPlayerInventory, this, this.data);
    }
}
