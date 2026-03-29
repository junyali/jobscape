package io.github.junyali.jobscape.item;

import io.github.junyali.jobscape.JobScape;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class JobScapeItems {
	public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(JobScape.MODID);

	public static void register(IEventBus eventBus) {
		ITEMS.register(eventBus);
	}
}
