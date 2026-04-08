package net.aepherastudios.resourcefactories.block.entity.emerald_factory;

import net.aepherastudios.resourcefactories.block.RFBlockEntities;
import net.aepherastudios.resourcefactories.screen.menu.emerald_factory.EmeraldEmeraldFactoryMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class EmeraldEmeraldFactoryBlockEntity extends AbstractEmeraldFactoryBlockEntity {

    public EmeraldEmeraldFactoryBlockEntity(BlockPos pos, BlockState blockState) {
        super(RFBlockEntities.EMERALD_EMERALD_FACTORY.get(), pos, blockState);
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
        return new EmeraldEmeraldFactoryMenu(pContainerId, pPlayerInventory, this, this.data);
    }
}
