package io.github.junyali.jobscape.item;

import io.github.junyali.jobscape.JobScape;
import io.github.junyali.jobscape.entity.JobScapeEntities;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class JobScapeItems {
	public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(JobScape.MODID);

	public static final DeferredItem<DeferredSpawnEggItem> JOB_APPLICATION_SPAWN_EGG = ITEMS.registerItem("job_application_spawn_egg",
			properties -> new DeferredSpawnEggItem(
					JobScapeEntities.JOB_APPLICATION,
					0xFFFFFF,
					0xD3D3D3,
					properties
			));

	public static final DeferredItem<DeferredSpawnEggItem> JOBLET_SPAWN_EGG = ITEMS.registerItem("joblet_spawn_egg",
			properties -> new DeferredSpawnEggItem(
					JobScapeEntities.JOBLET,
					0xFFFFFF,
					0xA3A3A3,
					properties
			));

	public static final DeferredItem<DeferredSpawnEggItem> INTERN_SPAWN_EGG = ITEMS.registerItem("intern_spawn_egg",
			properties -> new DeferredSpawnEggItem(
					JobScapeEntities.INTERN,
				0xFFFFFF,
					0x394666,
					properties
			));

	public static final DeferredItem<DeferredSpawnEggItem> RECRUITER_SPAWN_EGG = ITEMS.registerItem("recruiter_spawn_egg",
			properties -> new DeferredSpawnEggItem(
					JobScapeEntities.RECRUITER,
					0x303030,
					0x394666,
					properties
			));

	public static final DeferredItem<DeferredSpawnEggItem> HR_MANAGER_SPAWN_EGG = ITEMS.registerItem("hr_manager_spawn_egg",
			properties -> new DeferredSpawnEggItem(
					JobScapeEntities.HR_MANAGER,
					0x303030,
					0x970B0B,
					properties
			));

	public static void register(IEventBus eventBus) {
		ITEMS.register(eventBus);
	}
}
