package net.dwebfoxs.italianspecialty.block.entity.renderer;

import net.dwebfoxs.italianspecialty.block.custom.CuttingBoardBlock;
import net.dwebfoxs.italianspecialty.block.entity.custom.CuttingBoardBlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.world.World;

public class CuttingBoardBlockRenderer implements BlockEntityRenderer<CuttingBoardBlockEntity>  {
    public CuttingBoardBlockRenderer(BlockEntityRendererFactory.Context context) {

    }
    @Override
    public void render(CuttingBoardBlockEntity entity, float tickDelta, MatrixStack matrices,
                       VertexConsumerProvider vertexConsumers, int light, int overlay) {
        World world = entity.getWorld();
        ItemStack stack = entity.getStack(0);
        if (world == null || stack.isEmpty()) return;

        ItemRenderer itemRenderer = MinecraftClient.getInstance().getItemRenderer();
        float direction = CuttingBoardBlock.getDirection(entity.getCachedState());
        int copies = stack.getCount() >= 2 ? 2 : 1;

        for (int i = 0; i < copies; i++) {
            matrices.push();
            matrices.translate(0.5f, 0.08f + i * 0.03f, 0.5f);
            matrices.scale(0.5f, 0.5f, 0.5f);
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(direction + i * 15f));
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(90f));

            itemRenderer.renderItem(stack, ModelTransformationMode.GUI, light, OverlayTexture.DEFAULT_UV, matrices, vertexConsumers, world, (int) entity.getPos().asLong());
            matrices.pop();
        }
    }
}
