package io.github.junyali.jobscape.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import io.github.junyali.jobscape.JobScape;
import io.github.junyali.jobscape.entity.custom.JobApplicationEntity;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class JobApplicationEntityModel extends EntityModel<JobApplicationEntity> {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
			ResourceLocation.fromNamespaceAndPath(JobScape.MODID, "job_application"), "main"
	);

	private final ModelPart main;

	public JobApplicationEntityModel(ModelPart root) {
		this.main = root.getChild("main");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();

		PartDefinition main = root.addOrReplaceChild("main",
				CubeListBuilder.create(),
				PartPose.offset(0.0F, 24.0F, 0.0F));

		main.addOrReplaceChild("cube_r1",
				CubeListBuilder.create()
						.texOffs(-41, 0)
						.addBox(-16.0F, 0.0F, -1.0F, 32, 0, 41, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 1.5708F, 0.0F, 0.0F));

		return LayerDefinition.create(mesh, 64, 41);
	}

	@Override
	public void setupAnim(@NotNull JobApplicationEntity entity, float limbSwing, float limbSwingAmount,
	                      float ageInTicks, float netHeadYaw, float headPitch) {
		// not applicable
	}

	@Override
	public void renderToBuffer(@NotNull PoseStack poseStack, @NotNull VertexConsumer buffer, int packedLight,
	                           int packedOverlay, int colour) {
		main.render(poseStack, buffer, packedLight, packedOverlay, colour);
	}
}
