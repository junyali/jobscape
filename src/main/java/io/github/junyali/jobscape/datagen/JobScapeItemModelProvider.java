package io.github.junyali.jobscape.datagen;

import io.github.junyali.jobscape.JobScape;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class JobScapeItemModelProvider extends ItemModelProvider {
	public JobScapeItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper){
		super(output, JobScape.MODID, existingFileHelper);
	}

	@Override
	protected void registerModels() {

	}
}
