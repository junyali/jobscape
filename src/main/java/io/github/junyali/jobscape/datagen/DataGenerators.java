package io.github.junyali.jobscape.datagen;

import io.github.junyali.jobscape.JobScape;
import io.github.junyali.jobscape.datagen.worldgen.JobScapeStructurePoolProvider;
import io.github.junyali.jobscape.datagen.worldgen.JobScapeStructureProvider;
import io.github.junyali.jobscape.datagen.worldgen.JobScapeStructureSetProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = JobScape.MODID)
public class DataGenerators {
	@SubscribeEvent
	public static void gatherData(GatherDataEvent event) {
		DataGenerator generator = event.getGenerator();
		PackOutput packOutput = generator.getPackOutput();
		ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
		CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

		BlockTagsProvider blockTagsProvider = new JobScapeBlockTagProvider(packOutput, lookupProvider, existingFileHelper);

		// CLIENT
		generator.addProvider(event.includeClient(), new JobScapeItemModelProvider(packOutput, existingFileHelper));
		generator.addProvider(event.includeClient(), new JobScapeLanguageProvider(packOutput, "en_us"));

		// SERVER
		generator.addProvider(event.includeServer(), blockTagsProvider);
		generator.addProvider(event.includeServer(), new JobScapeItemTagProvider(packOutput, lookupProvider, blockTagsProvider.contentsGetter(), existingFileHelper));
		generator.addProvider(event.includeServer(), new JobScapeLootTableProvider(packOutput, lookupProvider));
		generator.addProvider(event.includeServer(), new DatapackBuiltinEntriesProvider(
				packOutput,
				lookupProvider,
				new RegistrySetBuilder()
						.add(Registries.TEMPLATE_POOL, JobScapeStructurePoolProvider::bootstrap)
						.add(Registries.STRUCTURE, JobScapeStructureProvider::bootstrap)
						.add(Registries.STRUCTURE_SET, JobScapeStructureSetProvider::bootstrap),
				Set.of(JobScape.MODID)
		));
	}
}
