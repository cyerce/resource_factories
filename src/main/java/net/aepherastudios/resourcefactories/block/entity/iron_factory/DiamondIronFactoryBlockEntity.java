package net.aepherastudios.resourcefactories.block.entity.iron_factory;

import net.aepherastudios.resourcefactories.block.RFBlockEntities;
import net.aepherastudios.resourcefactories.screen.menu.iron_factory.DiamondIronFactoryMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class DiamondIronFactoryBlockEntity extends AbstractIronFactoryBlockEntity {

    public DiamondIronFactoryBlockEntity(BlockPos pos, BlockState blockState) {
        super(RFBlockEntities.DIAMOND_IRON_FACTORY.get(), pos, blockState);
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
        return new DiamondIronFactoryMenu(pContainerId, pPlayerInventory, this, this.data);
    }
}
