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
		if (isPatrolLeaderRecruiterKilledByPlayer(event)) {
			Player player = (Player) event.getSource().getEntity();
			if (player != null) {
				applyUnemploymentEffect(player);
			}
		}
	}

	private static boolean isPatrolLeaderRecruiterKilledByPlayer(LivingDeathEvent event) {
		return event.getSource().getEntity() instanceof Player
				&& event.getEntity() instanceof RecruiterEntity recruiter
				&& recruiter.isPatrolLeader();
	}

	private static void applyUnemploymentEffect(Player player) {
		MobEffectInstance unemployment = new MobEffectInstance(
				JobScapeEffects.UNEMPLOYMENT_EFFECT,
				120000,
				0,
				false,
				true,
				true
		);
		player.addEffect(unemployment);
	}
}
