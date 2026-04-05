package io.github.junyali.jobscape.effect;

import io.github.junyali.jobscape.JobScape;
import io.github.junyali.jobscape.effect.custom.CaffeinatedEffect;
import io.github.junyali.jobscape.effect.custom.ExhaustionEffect;
import io.github.junyali.jobscape.effect.custom.RecruitmentEffect;
import io.github.junyali.jobscape.effect.custom.UnemploymentEffect;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class JobScapeEffects {
	public static final DeferredRegister<MobEffect> MOB_EFFECTS =
			DeferredRegister.create(BuiltInRegistries.MOB_EFFECT, JobScape.MODID);

	public static final Holder<MobEffect> UNEMPLOYMENT_EFFECT = MOB_EFFECTS.register("unemployment",
			() -> new UnemploymentEffect(
					MobEffectCategory.HARMFUL,
					0xC0C0C0
			)
	);

	public static final Holder<MobEffect> RECRUITMENT_EFFECT = MOB_EFFECTS.register("recruitment",
			() -> new RecruitmentEffect(
					MobEffectCategory.HARMFUL,
					0xD0D0D0
			)
	);

	public static final Holder<MobEffect> CAFFEINATED_EFFECT = MOB_EFFECTS.register("caffeinated",
			() -> new CaffeinatedEffect(
					MobEffectCategory.BENEFICIAL,
					0xFDFF76
			)
	);

	public static final Holder<MobEffect> EXHAUSTION_EFFECT = MOB_EFFECTS.register("exhaustion",
			() -> new ExhaustionEffect(
					MobEffectCategory.HARMFUL,
					0x764857
			)
	);

	public static void register(IEventBus eventBus) {
		MOB_EFFECTS.register(eventBus);
	}
}
