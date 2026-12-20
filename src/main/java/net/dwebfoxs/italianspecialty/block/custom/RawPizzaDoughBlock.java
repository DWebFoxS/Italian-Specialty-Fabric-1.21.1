package net.dwebfoxs.italianspecialty.block.custom;

import com.mojang.serialization.MapCodec;
import net.dwebfoxs.italianspecialty.block.ItaSpBlocks;
import net.dwebfoxs.italianspecialty.item.ItaSpItems;
import net.minecraft.block.*;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.DirectionProperty;
import net.minecraft.state.property.IntProperty;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.Hand;
import net.minecraft.util.ItemActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

public class RawPizzaDoughBlock extends Block {
    public static final MapCodec<RawPizzaDoughBlock> CODEC = createCodec(RawPizzaDoughBlock::new);
    public static final DirectionProperty FACING = HorizontalFacingBlock.FACING;
    public static final IntProperty STAGE = IntProperty.of("stage", 0, 3);
    private static final VoxelShape SHAPE_STAGE_0 = VoxelShapes.union(
            Block.createCuboidShape(4, 0, 4, 12, 5, 12),
            Block.createCuboidShape(5, 5, 5, 11, 6, 11)
    );
    private static final VoxelShape SHAPE_STAGE_1 = Block.createCuboidShape(3, 0, 3, 13, 4, 13);
    private static final VoxelShape SHAPE_STAGE_2 = Block.createCuboidShape(2, 0, 2, 14, 2, 14);

    public RawPizzaDoughBlock(Settings settings) {
        super(settings);
        setDefaultState(getStateManager().getDefaultState()
                .with(FACING, Direction.NORTH)
                .with(STAGE, 0));
    }

    @Override
    protected MapCodec<? extends Block> getCodec() {
        return CODEC;
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(FACING, STAGE);
    }

    @Override
    public BlockState getPlacementState(ItemPlacementContext ctx) {
        return getDefaultState()
                .with(FACING, ctx.getHorizontalPlayerFacing().getOpposite())
                .with(STAGE, 0);
    }

    @Override
    protected BlockState rotate(BlockState state, BlockRotation rotation) {
        return state.with(FACING, rotation.rotate(state.get(FACING)));
    }

    @Override
    protected BlockState mirror(BlockState state, BlockMirror mirror) {
        return state.rotate(mirror.getRotation(state.get(FACING)));
    }

    @Override
    protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return switch (state.get(STAGE)) {
            case 0 -> SHAPE_STAGE_0;
            case 1 -> SHAPE_STAGE_1;
            case 2 -> SHAPE_STAGE_2;
            default -> SHAPE_STAGE_0;
        };
    }

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return getOutlineShape(state, world, pos, context);
    }

    @Override
    protected ItemActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos,
                                             PlayerEntity player, Hand hand, BlockHitResult hit) {
        if (stack.isOf(ItaSpItems.ROLLING_PIN)) {
            if (!world.isClient) {
                int currentStage = state.get(STAGE);
                if (currentStage >= 2) {
                    world.setBlockState(pos, ItaSpBlocks.RAW_PIZZA.getDefaultState()
                            .with(RawPizzaBlock.FACING, state.get(FACING)), Block.NOTIFY_ALL);
                } else {
                    world.setBlockState(pos, state.with(STAGE, currentStage + 1), Block.NOTIFY_ALL);
                }
            }
            return ItemActionResult.SUCCESS;
        }

        return ItemActionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }
}