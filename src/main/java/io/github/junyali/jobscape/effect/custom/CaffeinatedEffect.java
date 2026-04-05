package io.github.junyali.jobscape.effect.custom;

import io.github.junyali.jobscape.JobScape;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import org.jetbrains.annotations.NotNull;

public class CaffeinatedEffect extends MobEffect {
	private static final ResourceLocation SPEED_ID =
			ResourceLocation.fromNamespaceAndPath(JobScape.MODID, "caffeinated_speed");
	private static final ResourceLocation HASTE_ID =
			ResourceLocation.fromNamespaceAndPath(JobScape.MODID, "caffeinated_haste");

	public CaffeinatedEffect(MobEffectCategory category, int colour) {
		super(category, colour);
		this.addAttributeModifier(
				Attributes.MOVEMENT_SPEED,
				SPEED_ID,
				0.25,
				AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
		);
		this.addAttributeModifier(
				Attributes.BLOCK_BREAK_SPEED,
				HASTE_ID,
				0.50,
				AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
		);
	}

	@Override
	public boolean applyEffectTick(@NotNull LivingEntity entity, int amplifier) {
		return true;
	}

	@Override
	public boolean shouldApplyEffectTickThisTick(int tickCount, int amplifier) {
		return false;
	}
}
