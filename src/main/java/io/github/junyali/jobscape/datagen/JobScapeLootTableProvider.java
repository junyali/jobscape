package io.github.junyali.jobscape.datagen;

import io.github.junyali.jobscape.datagen.loot.JobScapeChestLoot;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class JobScapeLootTableProvider extends LootTableProvider {
	public JobScapeLootTableProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
		super(output, Set.of(), List.of(
				new SubProviderEntry(
						JobScapeChestLoot::new,
						LootContextParamSets.CHEST
				)
		), registries);
	}
}
