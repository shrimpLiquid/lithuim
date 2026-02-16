// Made with Blockbench 5.0.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

public class Modelgrimble<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
			new ResourceLocation("modid", "grimble"), "main");
	private final ModelPart main1;
	private final ModelPart main;
	private final ModelPart head;
	private final ModelPart bone2;
	private final ModelPart bone3;
	private final ModelPart fl;
	private final ModelPart fl2;
	private final ModelPart bone4;
	private final ModelPart bone5;

	public Modelgrimble(ModelPart root) {
		this.main1 = root.getChild("main1");
		this.main = this.main1.getChild("main");
		this.head = this.main1.getChild("head");
		this.bone2 = this.main1.getChild("bone2");
		this.bone3 = this.main1.getChild("bone3");
		this.fl = this.main1.getChild("fl");
		this.fl2 = this.main1.getChild("fl2");
		this.bone4 = this.main1.getChild("bone4");
		this.bone5 = this.main1.getChild("bone5");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition main1 = partdefinition.addOrReplaceChild("main1", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.5F, 19.0F, 0.0F, 0.0F, 1.5708F, 0.0F));

		PartDefinition main = main1.addOrReplaceChild("main", CubeListBuilder.create().texOffs(0, 0).addBox(-8.0F,
				-9.0F, -6.0F, 17.0F, 9.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offset(-0.5F, 1.0F, 0.0F));

		PartDefinition head = main1.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 20).addBox(-0.5F,
				-2.0F, -4.0F, 7.0F, 5.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(9.0F, -5.0F, 0.0F));

		PartDefinition bone2 = main1.addOrReplaceChild("bone2", CubeListBuilder.create().texOffs(28, 20).addBox(-2.05F,
				-1.0F, -1.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-6.0F, 0.0F, -4.75F));

		PartDefinition bone3 = main1.addOrReplaceChild("bone3", CubeListBuilder.create().texOffs(28, 29).addBox(-2.05F,
				-1.0F, -1.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-6.0F, 0.0F, 2.8F));

		PartDefinition fl = main1.addOrReplaceChild("fl", CubeListBuilder.create().texOffs(0, 32).addBox(-2.3F, -1.0F,
				-1.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(7.25F, 0.0F, -4.75F));

		PartDefinition fl2 = main1.addOrReplaceChild("fl2", CubeListBuilder.create().texOffs(12, 32).addBox(-2.3F,
				-1.0F, -1.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(7.25F, 0.0F, 2.8F));

		PartDefinition bone4 = main1.addOrReplaceChild("bone4", CubeListBuilder.create().texOffs(24, 38).addBox(-1.8F,
				-1.0F, -1.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.25F, 0.0F, -4.75F));

		PartDefinition bone5 = main1.addOrReplaceChild("bone5", CubeListBuilder.create().texOffs(36, 38).addBox(-1.8F,
				-1.0F, 6.55F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.25F, 0.0F, -4.75F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw,
			float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay,
			float red, float green, float blue, float alpha) {
		main1.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}