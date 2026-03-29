package io.github.junyali.jobscape.event;

import io.github.junyali.jobscape.JobScape;
import io.github.junyali.jobscape.effect.JobScapeEffects;
import io.github.junyali.jobscape.entity.custom.RecruiterEntity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;

@EventBusSubscriber(modid = JobScape.MODID)
public class JobScapeEvents {
	@SubscribeEvent
	public static void onLivingDeath(LivingDeathEvent event) {
		if (!(event.getSource().getEntity() instanceof Player player)) return;
		if (!(event.getEntity() instanceof RecruiterEntity recruiter)) return;
		if (!recruiter.isPatrolLeader()) return;

		player.addEffect(new MobEffectInstance(
				JobScapeEffects.UNEMPLOYMENT_EFFECT,
				120000,
				0,
				false,
				true,
				true
		));
	}
}
