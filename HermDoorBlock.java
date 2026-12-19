package com.example.protivogaz;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class HermDoorBlock extends HorizontalDirectionalBlock {
    public static final BooleanProperty OPEN = BlockStateProperties.OPEN;

    // закрытая: толстая панель (3/16) у «задней» стороны
    private static final VoxelShape CLOSED_N = Block.box(0, 0, 13, 16, 16, 16);
    private static final VoxelShape CLOSED_E = Block.box(0, 0, 0, 3, 16, 16);
    private static final VoxelShape CLOSED_S = Block.box(0, 0, 0, 16, 16, 3);
    private static final VoxelShape CLOSED_W = Block.box(13, 0, 0, 16, 16, 16);
    // открытая: створка отведена к петле (узкая панель, без коллизии)
    private static final VoxelShape OPEN_N = Block.box(0, 0, 13, 3, 16, 16);
    private static final VoxelShape OPEN_E = Block.box(0, 0, 0, 3, 16, 3);
    private static final VoxelShape OPEN_S = Block.box(13, 0, 0, 16, 16, 3);
    private static final VoxelShape OPEN_W = Block.box(13, 0, 13, 16, 16, 16);

    public HermDoorBlock(Properties props) {
        super(props);
        registerDefaultState(stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(OPEN, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, OPEN);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        return defaultBlockState().setValue(FACING, ctx.getHorizontalDirection().getOpposite()).setValue(OPEN, false);
    }

    private static VoxelShape shapeFor(Direction dir, boolean open) {
        return switch (dir) {
            case EAST -> open ? OPEN_E : CLOSED_E;
            case SOUTH -> open ? OPEN_S : CLOSED_S;
            case WEST -> open ? OPEN_W : CLOSED_W;
            default -> open ? OPEN_N : CLOSED_N;
        };
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext ctx) {
        return shapeFor(state.getValue(FACING), state.getValue(OPEN));
    }

    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext ctx) {
        return state.getValue(OPEN) ? Shapes.empty() : shapeFor(state.getValue(FACING), false);
    }

    @Override
    public boolean isPathfindable(BlockState state, BlockGetter level, BlockPos pos, PathComputationType type) {
        return type == PathComputationType.LAND && state.getValue(OPEN);
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player,
                                 InteractionHand hand, BlockHitResult hit) {
        if (hand != InteractionHand.MAIN_HAND) {
            return InteractionResult.PASS;
        }
        boolean hasWrench = player.getMainHandItem().is(ModItems.WRENCH.get())
                || player.getOffhandItem().is(ModItems.WRENCH.get());

        if (hasWrench) {
            boolean open = !state.getValue(OPEN);
            level.setBlock(pos, state.setValue(OPEN, open), 3);
            level.playSound(null, pos, open ? SoundEvents.IRON_DOOR_OPEN : SoundEvents.IRON_DOOR_CLOSE,
                    SoundSource.BLOCKS, 1.0F, 0.8F);
            level.gameEvent(player, open ? GameEvent.BLOCK_OPEN : GameEvent.BLOCK_CLOSE, pos);
            return InteractionResult.sidedSuccess(level.isClientSide);
        }

        if (!level.isClientSide) {
            player.displayClientMessage(Component.literal("Нужен гаечный ключ"), false);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}
