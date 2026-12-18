package net.dwebfoxs.italianspecialty.block.custom;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.*;

public class DriedAbomasumBlock extends HangingAbomasumBlock {
    public static final MapCodec<DriedAbomasumBlock> CODEC = createCodec(DriedAbomasumBlock::new);

    public DriedAbomasumBlock(Settings settings) {
        super(settings);
    }

    @Override
    protected MapCodec<? extends HorizontalFacingBlock> getCodec() {
        return CODEC;
    }
}