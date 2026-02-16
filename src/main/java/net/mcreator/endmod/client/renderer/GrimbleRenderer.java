package net.mcreator.endmod.client.renderer;

import net.minecraft.world.level.Level;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.endmod.procedures.GrimbleEntityVisualScaleProcedure;
import net.mcreator.endmod.entity.GrimbleEntity;
import net.mcreator.endmod.client.model.Modelgrimble;

import com.mojang.blaze3d.vertex.PoseStack;

public class GrimbleRenderer extends MobRenderer<GrimbleEntity, Modelgrimble<GrimbleEntity>> {
	public GrimbleRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelgrimble<GrimbleEntity>(context.bakeLayer(Modelgrimble.LAYER_LOCATION)), 0.5f);
	}

	@Override
	protected void scale(GrimbleEntity entity, PoseStack poseStack, float f) {
		Level world = entity.level();
		double x = entity.getX();
		double y = entity.getY();
		double z = entity.getZ();
		float scale = (float) GrimbleEntityVisualScaleProcedure.execute(entity);
		poseStack.scale(scale, scale, scale);
		poseStack.scale(entity.getAgeScale(), entity.getAgeScale(), entity.getAgeScale());
	}

	@Override
	public ResourceLocation getTextureLocation(GrimbleEntity entity) {
		return ResourceLocation.parse("end_mod:textures/entities/grimb.png");
	}
}