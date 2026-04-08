package io.github.junyali.jobscape.datagen.worldgen;

import com.mojang.datafixers.util.Pair;
import io.github.junyali.jobscape.JobScape;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.Pools;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.structure.pools.StructurePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorList;

import java.util.List;

public class JobScapeStructurePoolProvider {
	public static final ResourceKey<StructureTemplatePool> OFFICE_BUILDINGS = createKey("office_buildings");

	private static ResourceKey<StructureTemplatePool> createKey(String name) {
		return ResourceKey.create(Registries.TEMPLATE_POOL,
				ResourceLocation.fromNamespaceAndPath(JobScape.MODID, name));
	}

	public static void bootstrap(BootstrapContext<StructureTemplatePool> context) {
		HolderGetter<StructureTemplatePool> poolHolderGetter = context.lookup(Registries.TEMPLATE_POOL);
		Holder<StructureTemplatePool> structureTemplatePoolHolder = poolHolderGetter.getOrThrow(Pools.EMPTY);
		HolderGetter<StructureProcessorList> processorListHolderGetter = context.lookup(Registries.PROCESSOR_LIST);

		context.register(OFFICE_BUILDINGS, new StructureTemplatePool(
				structureTemplatePoolHolder,
				List.of(
						Pair.of(
								StructurePoolElement.single(
										JobScape.MODID + ":office_mini"
								),
								5
						),
						Pair.of(
								StructurePoolElement.single(
										JobScape.MODID + ":office_small"
								),
								3
						),
						Pair.of(
								StructurePoolElement.single(
										JobScape.MODID + ":office_medium"
								),
								2
						),
						Pair.of(
								StructurePoolElement.single(
										JobScape.MODID + ":office_large"
								),
								1
						)
				),
				StructureTemplatePool.Projection.RIGID
		));
	}
}
