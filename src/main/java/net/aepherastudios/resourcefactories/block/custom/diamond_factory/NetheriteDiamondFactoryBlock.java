package net.aepherastudios.resourcefactories.block.custom.diamond_factory;

import com.mojang.serialization.MapCodec;
import net.aepherastudios.resourcefactories.block.RFBlockEntities;
import net.aepherastudios.resourcefactories.block.custom.AbstractCubeBlock;
import net.aepherastudios.resourcefactories.block.entity.diamond_factory.NetheriteDiamondFactoryBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

public class NetheriteDiamondFactoryBlock extends AbstractCubeBlock {
    public NetheriteDiamondFactoryBlock(Properties properties) {
        super(properties);
    }

    @Override
    public MapCodec getCodec() {
        return simpleCodec(NetheriteDiamondFactoryBlock::new);
    }

    @Override
    public void onRemove(BlockState pState, Level pLevel, BlockPos pPos, BlockState pNewState, boolean pIsMoving) {
        if(pState.getBlock() != pNewState.getBlock()){
            BlockEntity blockEntity = pLevel.getBlockEntity(pPos);
            if(blockEntity instanceof NetheriteDiamondFactoryBlockEntity){
                ((NetheriteDiamondFactoryBlockEntity) blockEntity).drops();
            }
        }
        super.onRemove(pState, pLevel, pPos, pNewState, pIsMoving);
    }

    @Override
    public ItemInteractionResult useItemOn(ItemStack pItemStack, BlockState pState, Level pLevel, BlockPos pPos, Player pPlayer, InteractionHand pHand, BlockHitResult pHit) {
        if (!pLevel.isClientSide()) {
            BlockEntity entity = pLevel.getBlockEntity(pPos);
            if(entity instanceof NetheriteDiamondFactoryBlockEntity factoryBlockEntity) {
                ((ServerPlayer) pPlayer).openMenu(factoryBlockEntity, pPos);
            } else {
                throw new IllegalStateException("Missing Container Provider :(");
            }
        }

        return ItemInteractionResult.sidedSuccess(pLevel.isClientSide());

    }

    @Override
    public BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new NetheriteDiamondFactoryBlockEntity(blockPos, blockState);
    }

    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level pLevel, BlockState pState, BlockEntityType<T> pBlockEntityType) {
        if(pLevel.isClientSide()) {
            return null;
        }

        return createTickerHelper(pBlockEntityType, RFBlockEntities.NETHERITE_DIAMOND_FACTORY.get(),
                (pLevel1, pPos, pState1, pBlockEntity) -> pBlockEntity.tick());
    }
}
