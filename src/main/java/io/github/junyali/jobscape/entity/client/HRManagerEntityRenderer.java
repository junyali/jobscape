package io.github.junyali.jobscape.entity.client;

import io.github.junyali.jobscape.JobScape;
import io.github.junyali.jobscape.entity.custom.HRManagerEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.EvokerRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.monster.Evoker;
import org.jetbrains.annotations.NotNull;

public class HRManagerEntityRenderer extends EvokerRenderer<Evoker> {
	private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(
			JobScape.MODID, "textures/entity/hr_manager.png"
	);

	public HRManagerEntityRenderer(EntityRendererProvider.Context context) {
		super(context);
	}

	@Override
	@NotNull
	public ResourceLocation getTextureLocation(@NotNull Evoker entity) {
		return TEXTURE;
	}
}
