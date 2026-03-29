package io.github.junyali.jobscape;

import com.mojang.logging.LogUtils;
import io.github.junyali.jobscape.entity.JobScapeEntities;
import io.github.junyali.jobscape.entity.client.JobApplicationEntityRenderer;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import org.slf4j.Logger;

@Mod(JobScape.MODID)
public class JobScape {
	public static final String MODID = "jobscape";
	private static final Logger LOGGER = LogUtils.getLogger();

	public JobScape(IEventBus modEventBus, ModContainer modContainer) {
		NeoForge.EVENT_BUS.register(this);
		JobScapeEntities.register(modEventBus);
	}

	@EventBusSubscriber(modid = MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
	public static class ClientModEvents {
		@SubscribeEvent
		public static void onClientSetup(FMLClientSetupEvent event) {
			EntityRenderers.register(JobScapeEntities.JOB_APPLICATION.get(), JobApplicationEntityRenderer::new);
		}
	}
}
