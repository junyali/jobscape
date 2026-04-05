package io.github.junyali.jobscape.effect.custom;

import io.github.junyali.jobscape.JobScape;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import org.jetbrains.annotations.NotNull;

public class ExhaustionEffect extends MobEffect {
	private static final ResourceLocation SLOWNESS_ID =
			ResourceLocation.fromNamespaceAndPath(JobScape.MODID, "exhaustion_slowness");
	private static final ResourceLocation MINING_FATIGUE_ID =
			ResourceLocation.fromNamespaceAndPath(JobScape.MODID, "exhaustion_mining_fatigue");

	public ExhaustionEffect(MobEffectCategory category, int colour) {
		super(category, colour);
		this.addAttributeModifier(
				Attributes.MOVEMENT_SPEED,
				SLOWNESS_ID,
				-0.15,
				AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
		);
		this.addAttributeModifier(
				Attributes.BLOCK_BREAK_SPEED,
				MINING_FATIGUE_ID,
				-0.10,
				AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
		);
	}

	@Override
	public boolean applyEffectTick(@NotNull LivingEntity entity, int amplifier) {
		if (!entity.hasEffect(MobEffects.DIG_SLOWDOWN)) {
			entity.addEffect(new MobEffectInstance(
					MobEffects.DIG_SLOWDOWN,
					80,
					amplifier,
					true,
					false
			));
		}
		return true;
	}

	@Override
	public boolean shouldApplyEffectTickThisTick(int tickCount, int amplifier) {
		return tickCount % 60 == 0;
	}
}
