package net.dwebfoxs.italianspecialty.block.entity.renderer;

import net.dwebfoxs.italianspecialty.block.entity.custom.CookingPotBlockEntity;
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

public class CookingPotBlockRenderer implements BlockEntityRenderer<CookingPotBlockEntity> {
    private static final float RADIUS = 0.15f;
    private static final float SCALE = 0.2f;
    private static final float BOB = 0.02f;
    private static final float BASE_Y = 0.56f;
    private static final float DRIFT = 0.01f;
    private static final float ROCK = 4f;
    public CookingPotBlockRenderer(BlockEntityRendererFactory.Context context) {

    }

    @Override
    public void render(CookingPotBlockEntity entity, float tickDelta, MatrixStack matrices,
                       VertexConsumerProvider vertexConsumers, int light, int overlay) {
        World world = entity.getWorld();
        if (world == null) return;

        int count = 0;
        for (int i = 0; i < 6; i++) if (!entity.getStack(i).isEmpty()) count++;
        if (count == 0) return;

        float now = world.getTime() + tickDelta;
        float r = count == 1 ? 0f : RADIUS;

        ItemRenderer itemRenderer = MinecraftClient.getInstance().getItemRenderer();

        int n = 0;
        for (int i = 0; i < 6; i++) {
            ItemStack stack = entity.getStack(i);
            if (stack.isEmpty()) continue;

            float phase = n * 1.7f;
            float theta = n * (360f / count);
            double rad = Math.toRadians(theta);

            double x = 0.5 + Math.cos(rad) * r + Math.sin(now / 17f + phase) * DRIFT;
            double z = 0.5 + Math.sin(rad) * r + Math.cos(now / 19f + phase) * DRIFT;
            double y = BASE_Y + Math.sin(now / 9f + phase) * BOB;

            float rockX = (float) Math.sin(now / 11f + phase) * ROCK;
            float rockZ = (float) Math.cos(now / 13f + phase) * ROCK;

            matrices.push();
            matrices.translate(x, y, z);
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(n * 60f));
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-90f + rockX));
            matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(rockZ));
            matrices.scale(SCALE, SCALE, SCALE);

            itemRenderer.renderItem(stack, ModelTransformationMode.GUI, light, OverlayTexture.DEFAULT_UV,
                    matrices, vertexConsumers, world, (int) entity.getPos().asLong() + i);
            matrices.pop();
            n++;
        }
    }
}