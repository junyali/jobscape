package io.github.junyali.jobscape.entity.client;

import io.github.junyali.jobscape.JobScape;
import io.github.junyali.jobscape.entity.custom.JobApplicationEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class JobApplicationEntityRenderer extends MobRenderer<JobApplicationEntity, JobApplicationEntityModel> {
	private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(
			JobScape.MODID, "textures/entity/job_application.png"
	);

	public JobApplicationEntityRenderer(EntityRendererProvider.Context context) {
		super(context, new JobApplicationEntityModel(
				context.bakeLayer(JobApplicationEntityModel.LAYER_LOCATION)), 0.5f);
	}

	@NotNull
	@Override
	public ResourceLocation getTextureLocation(@NotNull JobApplicationEntity entity) {
		return TEXTURE;
	}
}
