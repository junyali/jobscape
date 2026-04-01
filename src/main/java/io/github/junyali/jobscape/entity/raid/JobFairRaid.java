package io.github.junyali.jobscape.entity.raid;

import io.github.junyali.jobscape.entity.JobScapeEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.BossEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.neoforge.event.EventHooks;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class JobFairRaid {
	private static final int PREP_TICKS = 200;
	private static final int SPAWN_RADIUS = 64;
	private static final double PLAYER_TRACK_RADIUS = 128.0;

	@SuppressWarnings("unchecked")
	private static final Map<EntityType<?>, int[]>[] WAVE_TABLE = new Map[] {
		Map.of(
				JobScapeEntities.RECRUITER.get(), new int[]{3, 4},
				JobScapeEntities.JOB_APPLICATION.get(), new int[]{1, 1}
		),
		Map.of(
				JobScapeEntities.INTERN.get(), new int[]{3, 5},
				JobScapeEntities.RECRUITER.get(), new int[]{4, 5},
				JobScapeEntities.JOB_APPLICATION.get(), new int[]{1, 2}
		),
		Map.of(
				JobScapeEntities.INTERN.get(), new int[]{4, 6},
				JobScapeEntities.RECRUITER.get(), new int[]{4, 6},
				JobScapeEntities.HR_MANAGER.get(), new int[]{1, 1},
				JobScapeEntities.JOB_APPLICATION.get(), new int[]{2, 3}
		),
		Map.of(
				JobScapeEntities.INTERN.get(), new int[]{5, 7},
				JobScapeEntities.RECRUITER.get(), new int[]{6, 9},
				JobScapeEntities.HR_MANAGER.get(), new int[]{1, 2},
				JobScapeEntities.JOB_APPLICATION.get(), new int[]{3, 4}
		),
		Map.of(
				JobScapeEntities.INTERN.get(), new int[]{6, 8},
				JobScapeEntities.RECRUITER.get(), new int[]{8, 10},
				JobScapeEntities.HR_MANAGER.get(), new int[]{2, 3},
				JobScapeEntities.JOB_APPLICATION.get(), new int[]{4, 5}
		),
		Map.of(
				JobScapeEntities.INTERN.get(), new int[]{8, 10},
				JobScapeEntities.RECRUITER.get(), new int[]{10, 12},
				JobScapeEntities.HR_MANAGER.get(), new int[]{3, 4},
				JobScapeEntities.JOB_APPLICATION.get(), new int[]{5, 6}
		)
	};

	private final ServerLevel level;
	private final BlockPos centre;
	private final int totalWaves;
	private final ServerBossEvent bossBar;
	private final List<Mob> activeRaiders = new ArrayList<>();

	private RaidPhase phase = RaidPhase.PREPARING;
	private int currentWave = 0;
	private int prepTicksElapsed = 0;
	private int totalRaidersThisWave = 0;
	private boolean finished = false;

	public enum RaidPhase {
		PREPARING,
		ACTIVE,
		VICTORY,
		DEFEAT
	}

	public JobFairRaid(ServerLevel level, BlockPos centre, int amplifier) {
		this.level = level;
		this.centre = centre;
		this.totalWaves = Math.min(4 + amplifier, WAVE_TABLE.length);
		this.bossBar = new ServerBossEvent(
				Component.literal("Job Fair"),
				BossEvent.BossBarColor.PURPLE,
				BossEvent.BossBarOverlay.NOTCHED_12
		);
		this.bossBar.setProgress(0.0f);
		this.bossBar.setVisible(true);
	}

	public static JobFairRaid start(ServerLevel level, BlockPos centre, int amplifier) {
		JobFairRaid raid = new JobFairRaid(level, centre, amplifier);
		JobScapeRaids.addRaid(raid);
		return raid;
	}

	public void tick() {
		if (finished) return;

		updatePlayerTracking();

		switch (phase) {
			case PREPARING  -> tickPreparing();
			case ACTIVE     -> tickActive();
			default         -> {}
		}
	}

	private void tickPreparing() {
		prepTicksElapsed++;
		float progress = (float) prepTicksElapsed / PREP_TICKS;
		bossBar.setProgress(Math.min(progress, 1.0f));
		bossBar.setName(Component.literal(
				"Job Fair - Wave " + (currentWave + 1) + " incoming..."
		));
		if (prepTicksElapsed >= PREP_TICKS) {
			prepTicksElapsed = 0;
			spawnWave(currentWave);
			phase = RaidPhase.ACTIVE;
		}
	}

	private void tickActive() {
		activeRaiders.removeIf(mob -> !mob.isAlive());
		int remaining = activeRaiders.size();
		float progress = totalRaidersThisWave > 0
				? (float) remaining / totalRaidersThisWave
				: 0.0f;
		bossBar.setProgress(Math.max(progress, 0.0f));
		bossBar.setName(Component.literal(
				"Job Fair - Wave " + (currentWave + 1) + " (" + remaining + " remaining)"
		));
		if (remaining == 0) {
			currentWave++;
			if (currentWave >= totalWaves) {
				triggerVictory();
			} else {
				phase = RaidPhase.PREPARING;
				bossBar.setProgress(0.0f);
			}
		}
	}

	private void spawnWave(int waveIndex) {
		if (waveIndex >= WAVE_TABLE.length) return;

		Map<EntityType<?>, int[]> waveData = WAVE_TABLE[waveIndex];
		activeRaiders.clear();
		totalRaidersThisWave = 0;

		for (Map.Entry<EntityType<?>, int[]> entry : waveData.entrySet()) {
			EntityType<?> entityType = entry.getKey();
			int[] minMax = entry.getValue();
			int min = minMax[0];
			int max = minMax[1];
			int count = min + level.getRandom().nextInt(max - min + 1);

			for (int i = 0; i < count; i++) {
				BlockPos spawnPos = findSpawnPosition();
				if (spawnPos == null) continue;

				var entity = entityType.create(level);
				if (entity instanceof Mob mob) {
					mob.moveTo(spawnPos.getX() + 0.5, spawnPos.getY(), spawnPos.getZ() + 0.5, 0f, 0f);
					EventHooks.finalizeMobSpawn(mob, level, level.getCurrentDifficultyAt(spawnPos), MobSpawnType.EVENT, null);
					level.addFreshEntity(mob);
					activeRaiders.add(mob);
					totalRaidersThisWave++;
				}
			}
		}

		playWaveSound();
	}

	private BlockPos findSpawnPosition() {
		for (int attempts = 0; attempts < 20; attempts++) {
			int x = centre.getX() + level.getRandom().nextIntBetweenInclusive(-SPAWN_RADIUS, SPAWN_RADIUS);
			int z = centre.getZ() + level.getRandom().nextIntBetweenInclusive(-SPAWN_RADIUS, SPAWN_RADIUS);
			int y = level.getHeight(Heightmap.Types.WORLD_SURFACE, x, z);

			BlockPos pos = new BlockPos(x, y, z);
			BlockState below = level.getBlockState(pos.below());
			if (below.isFaceSturdy(level, pos.below(), Direction.UP) && level.getBlockState(pos).isAir()) {
				return pos;
			}
		}
		return null;
	}

	private void triggerVictory() {
		phase = RaidPhase.VICTORY;
		finished = true;

		bossBar.setName(Component.literal("Job Fair - Repelled!"));
		bossBar.setProgress(1.0f);
		bossBar.setColor(BossEvent.BossBarColor.GREEN);
		playVictorySound();
		bossBar.removeAllPlayers();
		bossBar.setVisible(false);
		JobScapeRaids.removeRaid(this);
	}

	private void updatePlayerTracking() {
		List<ServerPlayer> nearbyPlayers = level.getPlayers(
				p -> p.distanceToSqr(centre.getX(), centre.getY(), centre.getZ())
					<= PLAYER_TRACK_RADIUS * PLAYER_TRACK_RADIUS
		);

		for (ServerPlayer player : nearbyPlayers) {
			bossBar.addPlayer(player);
		}

		for (ServerPlayer player : new ArrayList<>(bossBar.getPlayers())) {
			if (!nearbyPlayers.contains(player)) {
				bossBar.removePlayer(player);
			}
		}
	}

	private void playWaveSound() {
		for (ServerPlayer player : bossBar.getPlayers()) {
			player.level().playSound(
					null,
					player.getX(), player.getY(), player.getZ(),
					SoundEvents.RAID_HORN,
					SoundSource.NEUTRAL,
					100.0f,
					1.0f
			);
		}
	}

	private void playVictorySound() {
		for (ServerPlayer player : bossBar.getPlayers()) {
			player.level().playSound(
					null,
					player.getX(), player.getY(), player.getZ(),
					SoundEvents.UI_TOAST_CHALLENGE_COMPLETE,
					SoundSource.MASTER,
					80.0f,
					1.0f
			);
		}
	}

	public boolean isFinished() { return finished; }
	public BlockPos getCentre() { return centre; }
	public RaidPhase getPhase() { return phase; }
}
