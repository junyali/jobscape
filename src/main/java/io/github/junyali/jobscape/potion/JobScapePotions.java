package io.github.junyali.jobscape.potion;

import io.github.junyali.jobscape.JobScape;
import io.github.junyali.jobscape.effect.JobScapeEffects;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.Potion;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class JobScapePotions {
	public static final DeferredRegister<Potion> POTIONS =
			DeferredRegister.create(BuiltInRegistries.POTION, JobScape.MODID);

	public static final Holder<Potion> COFFEE_POTION =
			POTIONS.register("coffee_potion",
					() -> new Potion(new MobEffectInstance(
							JobScapeEffects.CAFFEINATED_EFFECT,
							12000,
							0
					))
			);

	public static void register(IEventBus eventBus) {
		POTIONS.register(eventBus);
	}
}
