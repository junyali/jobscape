package io.github.junyali.jobscape.entity.raid;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;

import java.util.ArrayList;
import java.util.List;

public class JobScapeRaids {
	private static final List<JobFairRaid> activeRaids = new ArrayList<>();

	public static void tick() {
		activeRaids.removeIf(JobFairRaid::isFinished);
		for (JobFairRaid raid : new ArrayList<>(activeRaids)) {
			raid.tick();
		}
	}

	public static void addRaid(JobFairRaid raid) {
		activeRaids.add(raid);
	}

	public static void removeRaid(JobFairRaid raid) {
		activeRaids.remove(raid);
	}

	public static boolean isRaidActiveNear(ServerLevel level, BlockPos pos) {
		return activeRaids.stream().anyMatch(raid ->
				raid.getCentre().distSqr(pos) < 256 * 256
		);
	}
}
