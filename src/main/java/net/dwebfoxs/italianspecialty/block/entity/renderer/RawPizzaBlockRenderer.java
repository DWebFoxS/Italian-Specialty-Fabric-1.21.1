package net.dwebfoxs.italianspecialty.block.entity.renderer;

import net.dwebfoxs.italianspecialty.block.custom.CuttingBoardBlock;
import net.dwebfoxs.italianspecialty.block.entity.custom.CookingPotBlockEntity;
import net.dwebfoxs.italianspecialty.block.entity.custom.CuttingBoardBlockEntity;
import net.dwebfoxs.italianspecialty.block.entity.custom.RawPizzaBlockEntity;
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
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;

public class RawPizzaBlockRenderer implements BlockEntityRenderer<RawPizzaBlockEntity> {
    private static final float SCALE = 0.2f;
    private static final float MAX_RADIUS = 0.35f;
    private static final float SURFACE_Y = 0.07f;
    private static final double GOLDEN_ANGLE = 2.3999632;
    public RawPizzaBlockRenderer(BlockEntityRendererFactory.Context context) {

    }
    @Override
    public void render(RawPizzaBlockEntity entity, float tickDelta, MatrixStack matrices,
                       VertexConsumerProvider vertexConsumers, int light, int overlay) {
        World world = entity.getWorld();
        if (world == null) return;

        ItemRenderer itemRenderer = MinecraftClient.getInstance().getItemRenderer();
        double base = Math.floorMod(entity.getPos().asLong(), 360) * Math.PI / 180.0;

        for (int i = 0; i < 8; i++) {
            ItemStack stack = entity.getStack(i);
            if (stack.isEmpty()) continue;

            long seed = entity.getPos().asLong() * 341873128712L + i * 132897987541L;
            Random random = Random.create(seed);
            random.nextInt();

            double angle = base + i * GOLDEN_ANGLE + (random.nextDouble() - 0.5) * 0.8;
            double radius = MAX_RADIUS * Math.sqrt((i + 0.5) / 8.0) + (random.nextDouble() - 0.5) * 0.05;
            radius = Math.min(radius, MAX_RADIUS);
            float yaw = random.nextFloat() * 360f;

            double x = 0.5 + Math.cos(angle) * radius;
            double z = 0.5 + Math.sin(angle) * radius;
            double y = SURFACE_Y + i * 0.0005;

            matrices.push();
            matrices.translate(x, y, z);
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(yaw));
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-90f));
            matrices.scale(SCALE, SCALE, SCALE);

            itemRenderer.renderItem(stack, ModelTransformationMode.GUI, light, OverlayTexture.DEFAULT_UV,
                    matrices, vertexConsumers, world, (int) entity.getPos().asLong() + i);
            matrices.pop();
        }
    }
}
