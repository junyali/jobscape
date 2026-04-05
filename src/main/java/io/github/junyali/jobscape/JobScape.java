package io.github.junyali.jobscape;

import com.mojang.logging.LogUtils;
import io.github.junyali.jobscape.effect.JobScapeEffects;
import io.github.junyali.jobscape.entity.JobScapeEntities;
import io.github.junyali.jobscape.item.JobScapeItems;
import io.github.junyali.jobscape.potion.JobScapePotions;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import org.slf4j.Logger;

@Mod(JobScape.MODID)
public class JobScape {
	public static final String MODID = "jobscape";
	public static final Logger LOGGER = LogUtils.getLogger();

	public JobScape(IEventBus modEventBus, ModContainer modContainer) {
		JobScapeItems.register(modEventBus);
		JobScapeEntities.register(modEventBus);
		JobScapeEffects.register(modEventBus);
		JobScapePotions.register(modEventBus);

		modEventBus.addListener(JobScapeEntities::registerAttributes);
		modEventBus.addListener(this::addCreative);
	}

	private void addCreative(BuildCreativeModeTabContentsEvent event) {
		if (event.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
			event.accept(JobScapeItems.JOB_APPLICATION_SPAWN_EGG);
			event.accept(JobScapeItems.JOBLET_SPAWN_EGG);
			event.accept(JobScapeItems.INTERN_SPAWN_EGG);
			event.accept(JobScapeItems.RECRUITER_SPAWN_EGG);
			event.accept(JobScapeItems.HR_MANAGER_SPAWN_EGG);
		}
	}
}
