package net.aepherastudios.resourcefactories.block.entity.iron_factory;

import net.aepherastudios.resourcefactories.block.RFBlockEntities;
import net.aepherastudios.resourcefactories.screen.menu.iron_factory.GoldenIronFactoryMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class GoldenIronFactoryBlockEntity extends AbstractIronFactoryBlockEntity {

    public GoldenIronFactoryBlockEntity(BlockPos pos, BlockState blockState) {
        super(RFBlockEntities.GOLDEN_IRON_FACTORY.get(), pos, blockState);
    }

    @Override
    public int getMaxProgress() {
        return 200;
    }

    @Override
    public int getOutputCount() {
        return 2;
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int pContainerId, Inventory pPlayerInventory, Player pPlayer) {
        return new GoldenIronFactoryMenu(pContainerId, pPlayerInventory, this, this.data);
    }
}
