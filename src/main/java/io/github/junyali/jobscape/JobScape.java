package io.github.junyali.jobscape;

import com.mojang.logging.LogUtils;
import io.github.junyali.jobscape.entity.JobScapeEntities;
import io.github.junyali.jobscape.item.JobScapeItems;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(JobScape.MODID)
public class JobScape {
	public static final String MODID = "jobscape";
	private static final Logger LOGGER = LogUtils.getLogger();

	public JobScape(IEventBus modEventBus, ModContainer modContainer) {
		JobScapeItems.register(modEventBus);
		JobScapeEntities.register(modEventBus);

		modEventBus.addListener(JobScapeEntities::registerAttributes);
	}
}
