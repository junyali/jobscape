package io.github.junyali.jobscape.datagen.loot;

import io.github.junyali.jobscape.JobScape;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.LootTable;

import java.util.function.BiConsumer;

public class JobScapeChestLoot implements LootTableSubProvider {
	private final HolderLookup.Provider lookupProvider;

	public JobScapeChestLoot(HolderLookup.Provider lookupProvider) {
		this.lookupProvider = lookupProvider;
	}

	public static final ResourceKey<LootTable> OFFICE_COMMON_CHEST = ResourceKey.create(
			Registries.LOOT_TABLE,
			ResourceLocation.fromNamespaceAndPath(JobScape.MODID, "chests/office_common")
	);

	@Override
	public void generate(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> output) {
		output.accept(OFFICE_COMMON_CHEST, LootTable.lootTable()
		);
	}
}
