package net.dwebfoxs.italianspecialty.block.custom;

import com.mojang.serialization.MapCodec;
import net.dwebfoxs.italianspecialty.block.entity.custom.CuttingBoardBlockEntity;
import net.dwebfoxs.italianspecialty.item.ItaSpItems;
import net.dwebfoxs.italianspecialty.item.custom.KnifeItem;
import net.dwebfoxs.italianspecialty.recipe.CuttingRecipe;
import net.dwebfoxs.italianspecialty.recipe.CuttingRecipeInput;
import net.dwebfoxs.italianspecialty.recipe.ItaSpRecipes;
import net.dwebfoxs.italianspecialty.util.ItaSpTags;
import net.minecraft.block.*;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.DirectionProperty;
import net.minecraft.util.*;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class CuttingBoardBlock extends BlockWithEntity implements BlockEntityProvider {
    public static final MapCodec<CuttingBoardBlock> CODEC = CuttingBoardBlock.createCodec(CuttingBoardBlock::new);
    private static final VoxelShape SHAPE = Block.createCuboidShape(1.0, 0.0, 1.0, 15.0, 1.0, 15.0);
    public static final DirectionProperty FACING = HorizontalFacingBlock.FACING;

    public CuttingBoardBlock(Settings settings) {
        super(settings);
        setDefaultState(getStateManager().getDefaultState()
                .with(FACING, Direction.NORTH));
    }

    public static float getDirection(BlockState state) {
        return switch (state.get(FACING)) {
            case NORTH -> 0f;
            case WEST  -> 90f;
            case SOUTH -> 180f;
            case EAST  -> 270f;
            default    -> 0f;
        };
    }

    @Override
    protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return SHAPE;
    }

    @Override
    protected MapCodec<? extends BlockWithEntity> getCodec() {
        return CODEC;
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    @Override
    public @Nullable BlockState getPlacementState(ItemPlacementContext ctx) {
        return getDefaultState().with(FACING, ctx.getHorizontalPlayerFacing().getOpposite());
    }

    @Override
    protected BlockState rotate(BlockState state, BlockRotation rotation) {
        return state.with(FACING, rotation.rotate(state.get(FACING)));
    }

    @Override
    protected BlockState mirror(BlockState state, BlockMirror mirror) {
        return state.rotate(mirror.getRotation(state.get(FACING)));
    }

    @Nullable
    @Override
    public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new CuttingBoardBlockEntity(pos, state);
    }

    @Override
    protected BlockRenderType getRenderType(BlockState state) {
        return BlockRenderType.MODEL;
    }

    @Override
    protected void onStateReplaced(BlockState state, World world, BlockPos pos, BlockState newState, boolean moved) {
        if(state.getBlock() != newState.getBlock()) {
            BlockEntity blockEntity = world.getBlockEntity(pos);
            if(blockEntity instanceof CuttingBoardBlockEntity) {
                ItemScatterer.spawn(world, pos, ((CuttingBoardBlockEntity) blockEntity));
                world.updateComparators(pos, this);
            }
            super.onStateReplaced(state, world, pos, newState, moved);
        }
    }

    @Override
    protected ItemActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos,
                                             PlayerEntity player, Hand hand, BlockHitResult hit) {
        if (hand != Hand.MAIN_HAND) {
            return ItemActionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }
        if (!(world.getBlockEntity(pos) instanceof CuttingBoardBlockEntity cuttingBoard)) {
            return ItemActionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }
        ItemStack boardStack = cuttingBoard.getStack(0);
        if (stack.isIn(ItaSpTags.Items.KNIVES)) {
            if (boardStack.isEmpty()) {
                return ItemActionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
            }
            CuttingRecipeInput recipeInput = new CuttingRecipeInput(boardStack);
            var match = world.getRecipeManager().getFirstMatch(ItaSpRecipes.CUTTING_TYPE, recipeInput, world);
            if (match.isEmpty()) {
                return ItemActionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
            }
            if (!world.isClient) {
                ItemStack result = match.get().value().craft(recipeInput, world.getRegistryManager());
                boardStack.decrement(1);
                if (boardStack.isEmpty()) cuttingBoard.setStack(0, ItemStack.EMPTY);
                ItemScatterer.spawn(world, pos.getX() + 0.5, pos.getY() + 0.35, pos.getZ() + 0.5, result);
                stack.damage(1, player, LivingEntity.getSlotForHand(hand));
                world.playSound(null, pos, SoundEvents.ENTITY_SHEEP_SHEAR, SoundCategory.BLOCKS, 1.0f, 1.2f);
                cuttingBoard.markDirty();
                world.updateListeners(pos, state, state, 0);
            }
            return ItemActionResult.SUCCESS;
        }
        if (stack.isOf(Items.COBBLESTONE)) {
            if (!boardStack.isOf(ItaSpItems.DRIED_CHILLI_PEPPER)) {
                return ItemActionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
            }
            if (!world.isClient) {
                boardStack.decrement(1);
                if (boardStack.isEmpty()) cuttingBoard.setStack(0, ItemStack.EMPTY);
                ItemScatterer.spawn(world, pos.getX() + 0.5, pos.getY() + 0.35, pos.getZ() + 0.5, new ItemStack(ItaSpItems.CHILLI_POWDER));
                world.playSound(null, pos, SoundEvents.BLOCK_GRINDSTONE_USE, SoundCategory.BLOCKS, 1.0f, 1.2f);
                cuttingBoard.markDirty();
                world.updateListeners(pos, state, state, Block.NOTIFY_ALL);
            }
            return ItemActionResult.SUCCESS;
        }
        if (cuttingBoard.isEmpty() && !stack.isEmpty()) {
            if (!world.isClient) {
                ItemStack placed = stack.copy();
                cuttingBoard.setStack(0, placed);
                stack.decrementUnlessCreative(placed.getCount(), player);
                world.playSound(null, pos, SoundEvents.ENTITY_ITEM_PICKUP, SoundCategory.BLOCKS, 1f, 2f);

                cuttingBoard.markDirty();
                world.updateListeners(pos, state, state, 0);
            }
            return ItemActionResult.SUCCESS;
        }
        if (stack.isEmpty() && !player.isSneaking() && !cuttingBoard.isEmpty()) {
            if (!world.isClient) {
                player.setStackInHand(hand, cuttingBoard.getStack(0));
                cuttingBoard.clear();
                world.playSound(null, pos, SoundEvents.ENTITY_ITEM_PICKUP, SoundCategory.BLOCKS, 1f, 1f);

                cuttingBoard.markDirty();
                world.updateListeners(pos, state, state, 0);
            }
            return ItemActionResult.SUCCESS;
        }

        return ItemActionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }
}