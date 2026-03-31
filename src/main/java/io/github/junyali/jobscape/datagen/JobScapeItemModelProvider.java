package io.github.junyali.jobscape.datagen;

import io.github.junyali.jobscape.JobScape;
import io.github.junyali.jobscape.item.JobScapeItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class JobScapeItemModelProvider extends ItemModelProvider {
	public JobScapeItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper){
		super(output, JobScape.MODID, existingFileHelper);
	}

	@Override
	protected void registerModels() {
		basicItem(JobScapeItems.JOB_APPLICATION_SPAWN_EGG.get());
		basicItem(JobScapeItems.JOBLET_SPAWN_EGG.get());
		basicItem(JobScapeItems.INTERN_SPAWN_EGG.get());
		basicItem(JobScapeItems.RECRUITER_SPAWN_EGG.get());
		basicItem(JobScapeItems.HR_MANAGER_SPAWN_EGG.get());
	}
}
