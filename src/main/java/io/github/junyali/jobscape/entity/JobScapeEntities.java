package io.github.junyali.jobscape.entity;

import io.github.junyali.jobscape.JobScape;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class JobScapeEntities {
	public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
			DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, JobScape.MODID);

	public static void register(IEventBus eventBus) {
		ENTITY_TYPES.register(eventBus);
	}
}
