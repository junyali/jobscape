package io.github.junyali.jobscape.event;

import io.github.junyali.jobscape.JobScape;
import io.github.junyali.jobscape.effect.JobScapeEffects;
import io.github.junyali.jobscape.entity.custom.HRManagerEntity;
import io.github.junyali.jobscape.entity.custom.InternEntity;
import io.github.junyali.jobscape.entity.custom.RecruiterEntity;
import io.github.junyali.jobscape.entity.raid.JobFairRaid;
import io.github.junyali.jobscape.entity.raid.JobScapeRaids;
import io.github.junyali.jobscape.potion.JobScapePotions;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.ai.village.poi.PoiManager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.PotionItem;
import net.minecraft.world.item.alchemy.PotionBrewing;
import net.minecraft.world.item.alchemy.Potions;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.brewing.RegisterBrewingRecipesEvent;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.living.MobEffectEvent;
import net.neoforged.neoforge.event.entity.player.PlayerWakeUpEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

@EventBusSubscriber(modid = JobScape.MODID)
public class JobScapeEvents {
	@SubscribeEvent
	public static void onLivingDeath(LivingDeathEvent event) {
		if (isPatrolLeaderJobScapeIllagerKilledByPlayer(event)) {
			Player player = (Player) event.getSource().getEntity();
			if (player != null) {
				applyUnemploymentEffect(player);
			}
		}
	}

	private static boolean isPatrolLeaderJobScapeIllagerKilledByPlayer(LivingDeathEvent event) {
		if (!(event.getSource().getEntity() instanceof Player)) return false;

		return event.getEntity() instanceof RecruiterEntity recruiter && recruiter.isPatrolLeader()
				|| event.getEntity() instanceof InternEntity intern && intern.isPatrolLeader()
				|| event.getEntity() instanceof HRManagerEntity hrManager && hrManager.isPatrolLeader();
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

	@SubscribeEvent
	public static void onPlayerTick(PlayerTickEvent.Post event) {
		if (shouldConvertUnemploymentToRecruitment(event)) {
			Player player = event.getEntity();
			convertUnemploymentToRecruitment(player);
		}
	}

	private static boolean shouldConvertUnemploymentToRecruitment(PlayerTickEvent.Post event) {
		Player player = event.getEntity();

		if (player.level().isClientSide()) return false;
		if (player.tickCount % 20 != 0) return false;

		MobEffectInstance unemploymentEffect = player.getEffect(JobScapeEffects.UNEMPLOYMENT_EFFECT);
		if (unemploymentEffect == null) return false;

		ServerLevel serverLevel = (ServerLevel) player.level();
		return isInVillage(serverLevel, player);
	}

	private static void convertUnemploymentToRecruitment(Player player) {
		MobEffectInstance unemploymentEffect = player.getEffect(JobScapeEffects.UNEMPLOYMENT_EFFECT);
		assert unemploymentEffect != null;
		int amplifier = unemploymentEffect.getAmplifier();

		player.removeEffect(JobScapeEffects.UNEMPLOYMENT_EFFECT);
		player.addEffect(new MobEffectInstance(
				JobScapeEffects.RECRUITMENT_EFFECT,
				600,
				amplifier,
				false,
				true,
				true
		));
	}

	private static boolean isInVillage(ServerLevel level, Player player) {
		PoiManager poiManager = level.getPoiManager();
		return poiManager.getInRange(
				poi -> true,
				player.blockPosition(),
				64,
				PoiManager.Occupancy.IS_OCCUPIED
		).findAny().isPresent();
	}

	@SubscribeEvent
	public static void onEffectExpired(MobEffectEvent.Expired event) {
		if (isRecruitmentEffectExpiredOnPlayer(event)) {
			Player player = (Player) event.getEntity();
			// start raid
			startJobFairRaid(player, event.getEffectInstance());
		} else if (isCaffeinatedEffectExpiredOnPlayer(event)) {
			Player player = (Player) event.getEntity();
			assert event.getEffectInstance() != null;
			applyExhaustionEffect(player, event.getEffectInstance());
		}
	}

	private static boolean isRecruitmentEffectExpiredOnPlayer(MobEffectEvent.Expired event) {
		if (!(event.getEntity() instanceof Player)) return false;
		if (event.getEntity().level().isClientSide()) return false;

		MobEffectInstance effectInstance = event.getEffectInstance();
		return effectInstance != null && effectInstance.getEffect().is(JobScapeEffects.RECRUITMENT_EFFECT);
	}

	private static boolean isCaffeinatedEffectExpiredOnPlayer(MobEffectEvent.Expired event) {
		if (!(event.getEntity() instanceof Player)) return false;
		if (event.getEntity().level().isClientSide()) return false;

		MobEffectInstance effectInstance = event.getEffectInstance();
		return effectInstance != null && effectInstance.getEffect().is(JobScapeEffects.CAFFEINATED_EFFECT);
	}

	private static void startJobFairRaid(Player player, MobEffectInstance effectInstance) {
		ServerLevel serverLevel = (ServerLevel) player.level();
		BlockPos pos = player.blockPosition();
		if (JobScapeRaids.isRaidActiveNear(serverLevel, pos)) return;
		int amplifier = effectInstance.getAmplifier();
		JobFairRaid.start(serverLevel, pos, amplifier);
	}

	private static void applyExhaustionEffect(Player player, MobEffectInstance effectInstance) {
		int caffeinatedAmplifier = effectInstance.getAmplifier();
		int exhaustionAmplifier = (int)(Math.log(caffeinatedAmplifier + 2) / Math.log(2)) - 1;
		exhaustionAmplifier = Math.max(0, exhaustionAmplifier);

		player.addEffect(new MobEffectInstance(
				JobScapeEffects.EXHAUSTION_EFFECT,
				MobEffectInstance.INFINITE_DURATION,
				exhaustionAmplifier,
				false,
				true,
				true
		));
	}

	@SubscribeEvent
	public static void onPlayerWakeUp(PlayerWakeUpEvent event) {
		Player player = event.getEntity();
		if (!player.level().isClientSide() && !event.wakeImmediately()) {
			player.removeEffect(JobScapeEffects.EXHAUSTION_EFFECT);
		}
	}

	@SubscribeEvent
	public static void onServerTick(ServerTickEvent.Post event) {
		JobScapeRaids.tick();
	}

	@SubscribeEvent
	public static void onBrewingRecipeRegister(RegisterBrewingRecipesEvent event) {
		PotionBrewing.Builder builder = event.getBuilder();

		builder.addMix(
				Potions.WATER,
				Items.COCOA_BEANS,
				JobScapePotions.COFFEE_VARIANTS.getFirst()
		);
		for (int i = 0; i < JobScapePotions.COFFEE_VARIANTS.size() - 1; i++) {
			builder.addMix(
					JobScapePotions.COFFEE_VARIANTS.get(i),
					Items.SUGAR,
					JobScapePotions.COFFEE_VARIANTS.get(i + 1)
			);
		}
	}
}
