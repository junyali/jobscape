package io.github.junyali.jobscape.entity;

import io.github.junyali.jobscape.JobScape;
import io.github.junyali.jobscape.entity.custom.*;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class JobScapeEntities {
	public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
			DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, JobScape.MODID);

	public static final Supplier<EntityType<JobApplicationEntity>> JOB_APPLICATION =
			ENTITY_TYPES.register("job_application", () -> EntityType.Builder.of(JobApplicationEntity::new, MobCategory.MONSTER)
					.sized(0.6f, 1.95f).build("job_application"));

	public static final Supplier<EntityType<JobletEntity>> JOBLET =
			ENTITY_TYPES.register("joblet", () -> EntityType.Builder.of(JobletEntity::new, MobCategory.MONSTER)
					.sized(0.3f, 0.975f).build("joblet"));

	public static final Supplier<EntityType<InternEntity>> INTERN =
			ENTITY_TYPES.register("intern", () -> EntityType.Builder.of(InternEntity::new, MobCategory.MONSTER)
					.sized(0.6f, 1.95f).build("intern"));

	public static final Supplier<EntityType<RecruiterEntity>> RECRUITER =
			ENTITY_TYPES.register("recruiter", () -> EntityType.Builder.of(RecruiterEntity::new, MobCategory.MONSTER)
					.sized(0.6f, 1.95f).build("recruiter"));

	public static final Supplier<EntityType<HRManagerEntity>> HR_MANAGER =
			ENTITY_TYPES.register("hr_manager", () -> EntityType.Builder.of(HRManagerEntity::new, MobCategory.MONSTER)
					.sized(0.6f, 1.95f).build("hr_manager"));

	public static void register(IEventBus eventBus) {
		ENTITY_TYPES.register(eventBus);
	}

	public static void registerAttributes(EntityAttributeCreationEvent event) {
		event.put(JOB_APPLICATION.get(), JobApplicationEntity.createAttributes().build());
		event.put(JOBLET.get(), JobletEntity.createAttributes().build());
		event.put(INTERN.get(), InternEntity.createAttributes().build());
		event.put(RECRUITER.get(), RecruiterEntity.createAttributes().build());
		event.put(HR_MANAGER.get(), HRManagerEntity.createAttributes().build());
	}

	public static void registerSpawnPlacements(RegisterSpawnPlacementsEvent event) {
		event.register(
				JOB_APPLICATION.get(),
				SpawnPlacementTypes.ON_GROUND,
				Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
				JobApplicationEntity::checkJobApplicationSpawnRules,
				RegisterSpawnPlacementsEvent.Operation.REPLACE
		);
	}
}
