package net.dwebfoxs.italianspecialty.entity.client;

import net.dwebfoxs.italianspecialty.ItaliansSpecialty;
import net.dwebfoxs.italianspecialty.entity.custom.TunaEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

public class TunaRenderer extends MobEntityRenderer<TunaEntity, TunaModel<TunaEntity>> {
    public TunaRenderer(EntityRendererFactory.Context context) {
        super(context, new TunaModel<>(context.getPart(TunaModel.TUNA)), 0.5f);
    }

    @Override
    public Identifier getTexture(TunaEntity entity) {
        return Identifier.of(ItaliansSpecialty.MOD_ID, "textures/entity/tuna/tuna.png");
    }

    @Override
    public void render(TunaEntity livingEntity, float f, float g, MatrixStack matrixStack, VertexConsumerProvider vertexConsumerProvider, int i) {
        matrixStack.scale(1f, 1f, 1f);
        super.render(livingEntity, f, g, matrixStack, vertexConsumerProvider, i);
    }
}
