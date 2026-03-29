package io.github.junyali.jobscape.entity.client;

import io.github.junyali.jobscape.JobScape;
import io.github.junyali.jobscape.entity.custom.JobletEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class JobletEntityRenderer extends MobRenderer<JobletEntity, JobletEntityModel> {
	private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(
			JobScape.MODID, "textures/entity/joblet.png"
	);

	public JobletEntityRenderer(EntityRendererProvider.Context context) {
		super(context, new JobletEntityModel(
				context.bakeLayer(JobletEntityModel.LAYER_LOCATION)), 0.5f);
	}

	@NotNull
	@Override
	public ResourceLocation getTextureLocation(@NotNull JobletEntity entity) {
		return TEXTURE;
	}
}
