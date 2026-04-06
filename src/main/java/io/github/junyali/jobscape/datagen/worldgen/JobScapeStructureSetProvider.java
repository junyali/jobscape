package io.github.junyali.jobscape.datagen.worldgen;

import io.github.junyali.jobscape.JobScape;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureSet;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadStructurePlacement;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadType;

public class JobScapeStructureSetProvider {
	public static final ResourceKey<StructureSet> OFFICE_BUILDINGS = createKey("office_buildings");

	private static ResourceKey<StructureSet> createKey(String name) {
		return ResourceKey.create(Registries.STRUCTURE_SET,
				ResourceLocation.fromNamespaceAndPath(JobScape.MODID, name));
	}

	public static void bootstrap(BootstrapContext<StructureSet> context) {
		HolderGetter<Structure> structureHolderGetter = context.lookup(Registries.STRUCTURE);

		context.register(OFFICE_BUILDINGS, new StructureSet(
				structureHolderGetter.getOrThrow(JobScapeStructureProvider.OFFICE_BUILDING),
				new RandomSpreadStructurePlacement(
						40,
						16,
						RandomSpreadType.LINEAR,
						12345
				)
		));
	}
}
