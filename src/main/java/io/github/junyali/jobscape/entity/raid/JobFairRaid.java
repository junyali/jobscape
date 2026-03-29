package io.github.junyali.jobscape.entity.raid;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.BossEvent;
import net.minecraft.world.entity.Mob;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class JobFairRaid {
	private final ServerLevel level;
	private final BlockPos centre;
	private final int totalWaves;
	private final ServerBossEvent bossBar;
	private final List<Mob> activeRaiders = new ArrayList<>();
	private final Random random = new Random();

	private boolean finished = false;

	public JobFairRaid(ServerLevel level, BlockPos centre, int amplifier) {
		this.level = level;
		this.centre = centre;
		this.totalWaves = Math.min(4 + amplifier, 4);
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

	}

	public boolean isFinished() { return finished; }
	public BlockPos getCentre() { return centre; }
}
