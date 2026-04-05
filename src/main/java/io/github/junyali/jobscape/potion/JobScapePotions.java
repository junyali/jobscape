package io.github.junyali.jobscape.potion;

import io.github.junyali.jobscape.JobScape;
import io.github.junyali.jobscape.effect.JobScapeEffects;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.Potion;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.ArrayList;
import java.util.List;

public class JobScapePotions {
	public static final DeferredRegister<Potion> POTIONS =
			DeferredRegister.create(BuiltInRegistries.POTION, JobScape.MODID);

	public static final List<Holder<Potion>> COFFEE_VARIANTS = new ArrayList<>();

	public static final Holder<Potion> COFFEE = POTIONS.register("coffee",
			() -> new Potion(new MobEffectInstance(JobScapeEffects.CAFFEINATED_EFFECT, 12000, 0)));

	static {
		COFFEE_VARIANTS.add(COFFEE);
		for (int i = 1; i <= 5; i++) {
			final int level = i;
			int duration = 12000 + (level * 2400);
			Holder<Potion> variant = POTIONS.register("coffee_" + level,
					() -> new Potion(new MobEffectInstance(JobScapeEffects.CAFFEINATED_EFFECT, duration, level)));
			COFFEE_VARIANTS.add(variant);
		}
	}

	public static void register(IEventBus eventBus) {
		POTIONS.register(eventBus);
	}
}
