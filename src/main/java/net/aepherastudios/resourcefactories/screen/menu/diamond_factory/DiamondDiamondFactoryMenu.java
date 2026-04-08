package net.aepherastudios.resourcefactories.screen.menu.diamond_factory;

import net.aepherastudios.resourcefactories.block.RFBlocks;
import net.aepherastudios.resourcefactories.block.entity.diamond_factory.DiamondDiamondFactoryBlockEntity;
import net.aepherastudios.resourcefactories.screen.RFMenuTypes;
import net.aepherastudios.resourcefactories.screen.menu.AbstractItemProductionFactoryMenu;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.neoforge.items.SlotItemHandler;

public class DiamondDiamondFactoryMenu extends AbstractItemProductionFactoryMenu {

    public final DiamondDiamondFactoryBlockEntity blockEntity;
    private final Level level;
    private final ContainerData data;


    public DiamondDiamondFactoryMenu(int pContainerId, Inventory inv, FriendlyByteBuf extraData) {
        this(pContainerId, inv, inv.player.level().getBlockEntity(extraData.readBlockPos()),
                new SimpleContainerData(2));
    }

    public DiamondDiamondFactoryMenu(int pContainerId, Inventory inv, BlockEntity entity, ContainerData data){
        super(RFMenuTypes.DIAMOND_DIAMOND_FACTORY_MENU.get(), pContainerId);
        checkContainerSize(inv, 2);
        blockEntity = ((DiamondDiamondFactoryBlockEntity) entity);
        this.level = inv.player.level();
        this.data = data;

        this.addPlayerInventory(inv);
        this.addPlayerHotbar(inv);

        this.addSlot(new SlotItemHandler(blockEntity.itemHandler, 0, 80, 34));

        addDataSlots(data);
    }

    @Override
    public boolean stillValid(Player player) {
        return stillValid(ContainerLevelAccess.create(level, blockEntity.getBlockPos()),
                player, RFBlocks.DIAMOND_DIAMOND_FACTORY.get());
    }

    @Override
    public ContainerData getData() {
        return data;
    }
}
