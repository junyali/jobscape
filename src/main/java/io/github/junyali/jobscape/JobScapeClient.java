package io.github.junyali.jobscape;

import io.github.junyali.jobscape.entity.JobScapeEntities;
import io.github.junyali.jobscape.entity.client.JobApplicationEntityModel;
import io.github.junyali.jobscape.entity.client.JobApplicationEntityRenderer;
import io.github.junyali.jobscape.entity.client.JobletEntityModel;
import io.github.junyali.jobscape.entity.client.JobletEntityRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@Mod(value = JobScape.MODID, dist = Dist.CLIENT)
public class JobScapeClient {
	public JobScapeClient(IEventBus modEventBus) {
		modEventBus.addListener(this::registerLayerDefinitions);
		modEventBus.addListener(this::registerEntityRenderers);
	}

	private void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
		event.registerLayerDefinition(
				JobApplicationEntityModel.LAYER_LOCATION,
				JobApplicationEntityModel::createBodyLayer
		);
		event.registerLayerDefinition(
				JobletEntityModel.LAYER_LOCATION,
				JobletEntityModel::createBodyLayer
		);
	}

	private void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(
				JobScapeEntities.JOB_APPLICATION.get(),
				JobApplicationEntityRenderer::new
		);
		event.registerEntityRenderer(
				JobScapeEntities.JOBLET.get(),
				JobletEntityRenderer::new
		);
	}
}
