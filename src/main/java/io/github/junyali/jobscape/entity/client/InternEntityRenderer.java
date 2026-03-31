package io.github.junyali.jobscape.entity.client;

import io.github.junyali.jobscape.JobScape;
import io.github.junyali.jobscape.entity.custom.InternEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.PillagerRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.monster.Pillager;
import org.jetbrains.annotations.NotNull;

public class InternEntityRenderer extends PillagerRenderer {
	private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(
			JobScape.MODID, "textures/entity/intern.png"
	);

	public InternEntityRenderer(EntityRendererProvider.Context context) {
		super(context);
	}

	@Override
	@NotNull
	public ResourceLocation getTextureLocation(@NotNull Pillager entity) {
		return TEXTURE;
	}
}
