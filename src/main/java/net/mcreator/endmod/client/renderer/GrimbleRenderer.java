package net.mcreator.endmod.client.renderer;

import net.minecraft.world.level.Level;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.HierarchicalModel;

import net.mcreator.endmod.procedures.IsbabyProcedure;
import net.mcreator.endmod.entity.GrimbleEntity;
import net.mcreator.endmod.client.model.animations.grimbleAnimation;
import net.mcreator.endmod.client.model.Modelgrimble;

import com.mojang.blaze3d.vertex.PoseStack;

public class GrimbleRenderer extends MobRenderer<GrimbleEntity, Modelgrimble<GrimbleEntity>> {
	public GrimbleRenderer(EntityRendererProvider.Context context) {
		super(context, new AnimatedModel(context.bakeLayer(Modelgrimble.LAYER_LOCATION)), 0.5f);
	}

	@Override
	protected void scale(GrimbleEntity entity, PoseStack poseStack, float f) {
		Level world = entity.level();
		double x = entity.getX();
		double y = entity.getY();
		double z = entity.getZ();
		float scale = (float) IsbabyProcedure.execute(entity);
		poseStack.scale(scale, scale, scale);
	}

	@Override
	public ResourceLocation getTextureLocation(GrimbleEntity entity) {
		return ResourceLocation.parse("end_mod:textures/entities/grimble.png");
	}

	private static final class AnimatedModel extends Modelgrimble<GrimbleEntity> {
		private final ModelPart root;
		private final HierarchicalModel animator = new HierarchicalModel<GrimbleEntity>() {
			@Override
			public ModelPart root() {
				return root;
			}

			@Override
			public void setupAnim(GrimbleEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
				this.root().getAllParts().forEach(ModelPart::resetPose);
				this.animateWalk(grimbleAnimation.walk, limbSwing, limbSwingAmount, 1f, 1f);
			}
		};

		public AnimatedModel(ModelPart root) {
			super(root);
			this.root = root;
		}

		@Override
		public void setupAnim(GrimbleEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
			animator.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
			super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
		}
	}
}