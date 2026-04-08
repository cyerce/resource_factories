package net.aepherastudios.resourcefactories.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.Containers;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.ItemStackHandler;
import org.jetbrains.annotations.Nullable;

import javax.annotation.Nonnull;

public abstract class AbstractItemProductionFactoryBlockEntity extends BlockEntity implements MenuProvider {

    public static final int OUTPUT_SLOT = 0;

    protected final ContainerData data;
    private int progress = 0;
    public final ItemStackHandler itemHandler = new ItemStackHandler(2) {
        @Nonnull
        @Override
        public ItemStack extractItem(int slot, int amount, boolean simulate) {
            if (slot == OUTPUT_SLOT) return super.extractItem(slot, amount, simulate);
            return ItemStack.EMPTY;
        }
    };

    public AbstractItemProductionFactoryBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState blockState) {
        super(type, pos, blockState);
        this.data = new ContainerData() {
            @Override
            public int get(int i) {
                return switch (i) {
                    case 0 -> AbstractItemProductionFactoryBlockEntity.this.progress;
                    case 1 -> getMaxProgress();
                    default -> 0;
                };
            }

            @Override
            public void set(int i, int value) {
                if (i == 0) AbstractItemProductionFactoryBlockEntity.this.progress = value;
            }

            @Override
            public int getCount() {
                return 2;
            }
        };
    }

    public void drops() {
        SimpleContainer inventory = new SimpleContainer(itemHandler.getSlots());
        for (int i = 0; i < itemHandler.getSlots(); i++) {
            inventory.setItem(i, itemHandler.getStackInSlot(i));
        }
        Containers.dropContents(this.level, this.worldPosition, inventory);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.put("inventory", itemHandler.serializeNBT(registries));
        tag.putInt("progress", progress);
    }

    public void tick(){
        if (progress >= getMaxProgress()){
            ItemStack outputSlot = itemHandler.getStackInSlot(OUTPUT_SLOT);

            if (outputSlot.getCount() + getOutputCount() > 64){
                return;
            } else {
                if (outputSlot.isEmpty()) {
                    itemHandler.setStackInSlot(OUTPUT_SLOT, new ItemStack(getOutputItem(), getOutputCount()));
                } else {
                    outputSlot.grow(getOutputCount());
                }
                progress = 0;
            }
        } else {
            progress ++;
        }

        setChanged();
    }

    public abstract int getMaxProgress();
    public abstract int getOutputCount();
    public abstract Item getOutputItem();

    @Override
    public @Nullable abstract AbstractContainerMenu createMenu(int pContainerId, Inventory pPlayerInventory, Player pPlayer);

    @Override
    public abstract Component getDisplayName();

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        itemHandler.deserializeNBT(registries, tag.getCompound("inventory"));
        progress = tag.getInt("progress");
    }
}
