package net.dwebfoxs.italianspecialty.entity.client;

import net.dwebfoxs.italianspecialty.ItaliansSpecialty;
import net.dwebfoxs.italianspecialty.entity.custom.TunaEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;

public class TunaModel<T extends TunaEntity> extends SinglePartEntityModel<T> {
    public static final EntityModelLayer TUNA = new EntityModelLayer(Identifier.of(ItaliansSpecialty.MOD_ID, "tuna"), "main");

    private final ModelPart tuna;
    private final ModelPart body;
    private final ModelPart head;

    public TunaModel(ModelPart root) {
        this.tuna = root.getChild("tuna");
        this.body = this.tuna.getChild("body");
        this.head = this.body.getChild("head");
    }
    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData modelPartData = modelData.getRoot();
        ModelPartData tuna = modelPartData.addChild("tuna", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 24.0F, 0.0F));

        ModelPartData body = tuna.addChild("body", ModelPartBuilder.create().uv(0, 0).cuboid(-2.0F, -9.0F, -7.0F, 4.0F, 9.0F, 14.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 0.0F));

        ModelPartData head = body.addChild("head", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, -4.0F, -6.0F));

        ModelPartData head_r1 = head.addChild("head_r1", ModelPartBuilder.create().uv(20, 31).cuboid(-2.0F, -3.5F, -2.0F, 4.0F, 7.0F, 5.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, -1.0F, -1.25F, -0.5672F, 0.0F, 0.0F));

        ModelPartData mouth = head.addChild("mouth", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 2.0F, -1.0F));

        ModelPartData mouth_r1 = mouth.addChild("mouth_r1", ModelPartBuilder.create().uv(36, 17).cuboid(-1.5F, -0.5F, -2.5F, 3.0F, 1.0F, 5.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.6422F, -0.9775F, -0.0436F, 0.0F, 0.0F));

        ModelPartData bottom_fin = body.addChild("bottom_fin", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 0.0F, 0.0F));

        ModelPartData bottom_fin2_r1 = bottom_fin.addChild("bottom_fin2_r1", ModelPartBuilder.create().uv(12, 38).cuboid(0.0F, -3.0F, -2.0F, 0.0F, 6.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 1.0F, 4.0F, 0.6109F, 0.0F, 0.0F));

        ModelPartData bottom_fin_r1 = bottom_fin.addChild("bottom_fin_r1", ModelPartBuilder.create().uv(38, 40).cuboid(0.0F, -3.0F, -2.0F, 0.0F, 5.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 1.0F, -2.0F, 0.6109F, 0.0F, 0.0F));

        ModelPartData dorsal_fin = body.addChild("dorsal_fin", ModelPartBuilder.create().uv(0, 23).cuboid(0.0F, -5.0F, -5.0F, 0.0F, 5.0F, 10.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, -9.0F, 0.0F));

        ModelPartData fin1 = body.addChild("fin1", ModelPartBuilder.create().uv(38, 31).cuboid(-1.5F, -4.0F, 1.0F, 3.0F, 7.0F, 2.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, -4.0F, 6.0F));

        ModelPartData fin2 = fin1.addChild("fin2", ModelPartBuilder.create().uv(0, 38).cuboid(-1.5F, -3.0F, 0.0F, 3.0F, 5.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 3.0F));

        ModelPartData fin3 = fin2.addChild("fin3", ModelPartBuilder.create().uv(20, 43).cuboid(-1.0F, -2.0F, 0.0F, 2.0F, 3.0F, 2.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 3.0F));

        ModelPartData fin4 = fin3.addChild("fin4", ModelPartBuilder.create().uv(36, 0).cuboid(0.0F, -7.0F, 0.0F, 0.0F, 13.0F, 4.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 2.0F));

        ModelPartData left_fin = body.addChild("left_fin", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, -3.0F, -3.0F));

        ModelPartData left_fin_r1 = left_fin.addChild("left_fin_r1", ModelPartBuilder.create().uv(20, 23).cuboid(-2.0F, 0.0F, -4.0F, 4.0F, 0.0F, 8.0F, new Dilation(0.0F)), ModelTransform.of(4.0F, 0.0F, 2.0F, -0.1745F, 0.9163F, 0.0F));

        ModelPartData right_fin = body.addChild("right_fin", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, -3.0F, -3.0F));

        ModelPartData right_fin_r1 = right_fin.addChild("right_fin_r1", ModelPartBuilder.create().uv(20, 23).mirrored().cuboid(-2.0F, 0.0F, -4.0F, 4.0F, 0.0F, 8.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.of(-4.0F, 0.0F, 2.0F, -0.1745F, -0.9163F, 0.0F));
        return TexturedModelData.of(modelData, 64, 64);
    }
    @Override
    public void setAngles(TunaEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.getPart().traverse().forEach(ModelPart::resetTransform);
        this.setHeadAngles(netHeadYaw, headPitch);

        this.animateMovement(TunaAnimations.TUNA_SWIMMING, limbSwing, limbSwingAmount, 3f, 3f);
        this.updateAnimation(entity.idleAnimationState, TunaAnimations.TUNA_SWIMMING, ageInTicks, 2f);
    }

    private void setHeadAngles(float headYaw, float headPitch) {
        headYaw = MathHelper.clamp(headYaw, -30.0F, 30.0F);
        headPitch = MathHelper.clamp(headPitch, -25.0F, 45.0F);

        this.head.yaw = headYaw * 0.017453292F;
        this.head.pitch = headPitch * 0.017453292F;
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, int color) {
        tuna.render(matrices, vertexConsumer, light, overlay, color);
    }

    @Override
    public ModelPart getPart() {
        return tuna;
    }
}
