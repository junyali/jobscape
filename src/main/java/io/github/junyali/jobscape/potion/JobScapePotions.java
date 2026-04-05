package io.github.junyali.jobscape.potion;

import io.github.junyali.jobscape.JobScape;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.alchemy.Potion;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class JobScapePotions {
	public static final DeferredRegister<Potion> POTIONS =
			DeferredRegister.create(BuiltInRegistries.POTION, JobScape.MODID);

	public static void register(IEventBus eventBus) {
		POTIONS.register(eventBus);
	}
}
