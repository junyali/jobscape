package io.github.junyali.jobscape.effect;

import io.github.junyali.jobscape.JobScape;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class JobScapeEffects {
	public static final DeferredRegister<MobEffect> MOB_EFFECTS =
			DeferredRegister.create(BuiltInRegistries.MOB_EFFECT, JobScape.MODID);

	public static void register(IEventBus eventBus) {
		MOB_EFFECTS.register(eventBus);
	}
}
