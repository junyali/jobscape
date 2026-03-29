package io.github.junyali.jobscape.entity.client;

import io.github.junyali.jobscape.JobScape;
import io.github.junyali.jobscape.entity.custom.RecruiterEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.VindicatorRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.monster.Vindicator;
import org.jetbrains.annotations.NotNull;

public class RecruiterEntityRenderer extends VindicatorRenderer {
	private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(
			JobScape.MODID, "textures/entity/recruiter.png"
	);

	public RecruiterEntityRenderer(EntityRendererProvider.Context context) {
		super(context);
	}

	@Override
	@NotNull
	public ResourceLocation getTextureLocation(@NotNull Vindicator entity) {
		return TEXTURE;
	}
}
