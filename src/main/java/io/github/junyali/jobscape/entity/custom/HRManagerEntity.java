package io.github.junyali.jobscape.entity.custom;

import io.github.junyali.jobscape.entity.JobScapeEntities;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Evoker;
import net.minecraft.world.entity.monster.SpellcasterIllager;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.neoforged.neoforge.event.EventHooks;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class HRManagerEntity extends Evoker {
	public HRManagerEntity(EntityType<? extends Evoker> entityType, Level level) {
		super(entityType, level);
	}

	@NotNull
	public static AttributeSupplier.Builder createAttributes() {
		return Evoker.createAttributes()
				.add(Attributes.MAX_HEALTH, 36.0)
				.add(Attributes.MOVEMENT_SPEED, 0.32);
	}

	@Override
	public boolean checkSpawnRules(@NotNull LevelAccessor level, @NotNull MobSpawnType spawnType) {
		if (spawnType == MobSpawnType.SPAWNER) {
			return true;
		}

		return super.checkSpawnRules(level, spawnType);
	}

	@Override
	protected void registerGoals() {
		super.registerGoals();

		this.goalSelector.getAvailableGoals().removeIf(
				goal -> goal.getGoal() instanceof SpellcasterIllager.SpellcasterUseSpellGoal
		);
		this.goalSelector.addGoal(4, new HRManagerSummonJobletGoal());
	}

	private class HRManagerSummonJobletGoal extends SpellcasterIllager.SpellcasterUseSpellGoal {
		@Override
		protected void performSpellCasting() {
			ServerLevel serverLevel = (ServerLevel) HRManagerEntity.this.level();

			int count = 2 + serverLevel.getRandom().nextInt(2);
			for (int i = 0; i < count; i++) {
				Mob joblet = JobScapeEntities.JOBLET.get().create(serverLevel);
				if (joblet == null) continue;

				double offsetX = (serverLevel.getRandom().nextDouble() - 0.5) * 4.0;
				double offsetZ = (serverLevel.getRandom().nextDouble() - 0.5) * 4.0;
				joblet.moveTo(
						HRManagerEntity.this.getX() + offsetX,
						HRManagerEntity.this.getY() + 1.0,
						HRManagerEntity.this.getZ() + offsetZ,
						HRManagerEntity.this.getYRot(),
						0.0f
				);

				EventHooks.finalizeMobSpawn(joblet, serverLevel,
						serverLevel.getCurrentDifficultyAt(joblet.blockPosition()),
						MobSpawnType.MOB_SUMMONED, null);
				serverLevel.addFreshEntity(joblet);

				LivingEntity target = HRManagerEntity.this.getTarget();
				if (target != null) {
					joblet.setTarget(target);
				}
			}
		}

		@Override
		@NotNull
		protected SpellcasterIllager.IllagerSpell getSpell() {
			return SpellcasterIllager.IllagerSpell.SUMMON_VEX;
		}

		@Override
		protected int getCastingTime() {
			return 100;
		}

		@Override
		protected int getCastingInterval() {
			return 300;
		}

		@Override
		protected @Nullable SoundEvent getSpellPrepareSound() {
			return SoundEvents.EVOKER_PREPARE_SUMMON;
		}

		@Override
		protected int getCastWarmupTime() {
			return 20;
		}
	}
}
