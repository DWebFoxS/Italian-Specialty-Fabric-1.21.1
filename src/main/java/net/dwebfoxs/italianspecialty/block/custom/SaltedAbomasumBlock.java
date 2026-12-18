package net.dwebfoxs.italianspecialty.block.custom;

import com.mojang.serialization.MapCodec;
import net.dwebfoxs.italianspecialty.block.ItaSpBlocks;
import net.minecraft.block.*;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;

public class SaltedAbomasumBlock extends HangingAbomasumBlock{
    public static final MapCodec<SaltedAbomasumBlock> CODEC = createCodec(SaltedAbomasumBlock::new);
    private static final int MIN_DRYING_TIME = 6000;
    private static final int MAX_DRYING_TIME = 8400;

    public SaltedAbomasumBlock(Settings settings) {
        super(settings);
    }

    @Override
    protected MapCodec<? extends HorizontalFacingBlock> getCodec() {
        return CODEC;
    }

    @Override
    protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) {
        if (!world.isClient && !oldState.isOf(state.getBlock())) {
            int delay = MIN_DRYING_TIME + world.getRandom().nextInt(MAX_DRYING_TIME - MIN_DRYING_TIME + 1);
            world.scheduleBlockTick(pos, this, delay);
        }
    }

    @Override
    protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        world.setBlockState(pos, ItaSpBlocks.DRIED_ABOMASUM.getDefaultState().with(FACING, state.get(FACING)));
    }

    @Override
    public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
        if (random.nextInt(20) == 0) {
            world.addParticle(ParticleTypes.DRIPPING_DRIPSTONE_WATER,
                    pos.getX() + 0.5, pos.getY() + 0.1, pos.getZ() + 0.5, 0, 0, 0);
        }
    }
}