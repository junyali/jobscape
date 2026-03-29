package io.github.junyali.jobscape.datagen;

import io.github.junyali.jobscape.JobScape;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class JobScapeItemTagProvider extends ItemTagsProvider {
	public JobScapeItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider,
	                               CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper existingFileHelper) {
		super(output, lookupProvider, blockTags, JobScape.MODID, existingFileHelper);
	}

	@Override
	protected void addTags(HolderLookup.@NotNull Provider provider) {
		// TODO: check if there is a vanilla mc tag for spawn eggs, cause i sure as hell don't think there is
	}
}
