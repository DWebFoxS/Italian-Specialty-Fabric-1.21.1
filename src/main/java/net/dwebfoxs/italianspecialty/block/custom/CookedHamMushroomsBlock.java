package net.dwebfoxs.italianspecialty.block.custom;

import com.mojang.serialization.MapCodec;
import net.dwebfoxs.italianspecialty.item.ItaSpItems;
import net.dwebfoxs.italianspecialty.stats.ItaSpStats;
import net.minecraft.block.*;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.pathing.NavigationType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.IntProperty;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.ItemActionResult;
import net.minecraft.util.ItemScatterer;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.WorldView;
import net.minecraft.world.event.GameEvent;
import org.jetbrains.annotations.Nullable;

public class CookedHamMushroomsBlock extends HorizontalFacingBlock {
    private static final double[][] SLICE_BOXES = {
            {8, 1, 15, 8},
            {8, 8, 15, 15},
            {1, 8, 8, 15},
            {1, 1, 8, 8}
    };
    public static final MapCodec<CookedHamMushroomsBlock> CODEC = CookedHamMushroomsBlock.createCodec(CookedHamMushroomsBlock::new);
    public static final int MAX_BITES = 4;
    public static final IntProperty BITES = IntProperty.of("bites", 0, MAX_BITES - 1);
    private static final VoxelShape[][] SHAPES = new VoxelShape[4][MAX_BITES];

    static {
        for (int rot = 0; rot < 4; rot++) {
            for (int bites = 0; bites < MAX_BITES; bites++) {
                VoxelShape shape = VoxelShapes.empty();
                for (int s = bites; s < MAX_BITES; s++) {
                    double x1 = SLICE_BOXES[s][0], z1 = SLICE_BOXES[s][1];
                    double x2 = SLICE_BOXES[s][2], z2 = SLICE_BOXES[s][3];
                    for (int i = 0; i < rot; i++) {
                        double nx1 = 16 - z2, nx2 = 16 - z1;
                        double nz1 = x1, nz2 = x2;
                        x1 = nx1; x2 = nx2; z1 = nz1; z2 = nz2;
                    }
                    shape = VoxelShapes.union(shape, Block.createCuboidShape(x1, 0, z1, x2, 1, z2));
                }
                SHAPES[rot][bites] = shape;
            }
        }
    }

    public CookedHamMushroomsBlock(Settings settings) {
        super(settings);
        this.setDefaultState(this.stateManager.getDefaultState().with(BITES, 0));
    }

    @Override
    protected MapCodec<? extends HorizontalFacingBlock> getCodec() {
        return CODEC;
    }

    @Override
    protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        int rot = switch (state.get(FACING)) {
            case EAST -> 1;
            case SOUTH -> 2;
            case WEST -> 3;
            default -> 0;
        };
        return SHAPES[rot][state.get(BITES)];
    }

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return getOutlineShape(state, world, pos, context);
    }

    @Nullable
    @Override
    public BlockState getPlacementState(ItemPlacementContext ctx) {
        return this.getDefaultState().with(FACING, ctx.getHorizontalPlayerFacing().getOpposite());
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(FACING, BITES);
    }

    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        if (world.isClient) {
            if (tryEat(world, pos, state, player).isAccepted()) {
                return ActionResult.SUCCESS;
            }

            if (player.getStackInHand(Hand.MAIN_HAND).isEmpty()) {
                return ActionResult.CONSUME;
            }
        }

        return tryEat(world, pos, state, player);
    }

    @Override
    protected ItemActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos,
                                             PlayerEntity player, Hand hand, BlockHitResult hit) {
        if (stack.isOf(ItaSpItems.PIZZA_CUTTER)) {
            if (!world.isClient) {
                ItemStack slice = new ItemStack(ItaSpItems.COOKED_HAM_MUSHROOMS_SLICE);
                ItemScatterer.spawn(world, pos.getX() + 0.5, pos.getY() + 0.2, pos.getZ() + 0.5, slice);

                stack.damage(1, player, LivingEntity.getSlotForHand(hand));
                world.playSound(null, pos, SoundEvents.ENTITY_SHEEP_SHEAR, SoundCategory.BLOCKS, 1f, 1.4f);

                int bites = state.get(BITES);
                if (bites < MAX_BITES - 1) {
                    world.setBlockState(pos, state.with(BITES, bites + 1), Block.NOTIFY_ALL);
                } else {
                    world.removeBlock(pos, false);
                }
                world.emitGameEvent(player, GameEvent.BLOCK_CHANGE, pos);
            }
            return ItemActionResult.SUCCESS;
        }
        return ItemActionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }

    protected static ActionResult tryEat(WorldAccess world, BlockPos pos, BlockState state, PlayerEntity player) {
        if (!player.canConsume(false)) {
            return ActionResult.PASS;
        }

        player.incrementStat(ItaSpStats.EAT_PIZZA_SLICE);
        player.getHungerManager().add(6, 0.8F);
        int bites = state.get(BITES);
        world.emitGameEvent(player, GameEvent.EAT, pos);
        if (bites < MAX_BITES - 1) {
            world.setBlockState(pos, state.with(BITES, bites + 1), Block.NOTIFY_ALL);
        } else {
            world.removeBlock(pos, false);
            world.emitGameEvent(player, GameEvent.BLOCK_DESTROY, pos);
        }
        return ActionResult.SUCCESS;
    }

    @Override
    protected BlockState getStateForNeighborUpdate(
            BlockState state, Direction direction, BlockState neighborState, WorldAccess world, BlockPos pos, BlockPos neighborPos
    ) {
        return direction == Direction.DOWN && !state.canPlaceAt(world, pos)
                ? Blocks.AIR.getDefaultState()
                : super.getStateForNeighborUpdate(state, direction, neighborState, world, pos, neighborPos);
    }

    @Override
    protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
        return world.getBlockState(pos.down()).isSolid();
    }

    @Override
    protected int getComparatorOutput(BlockState state, World world, BlockPos pos) {
        return getComparatorOutput(state.get(BITES));
    }

    public static int getComparatorOutput(int bites) {
        return (MAX_BITES - bites) * 15 / MAX_BITES;
    }

    @Override
    protected boolean hasComparatorOutput(BlockState state) {
        return true;
    }

    @Override
    protected boolean canPathfindThrough(BlockState state, NavigationType type) {
        return false;
    }
}
