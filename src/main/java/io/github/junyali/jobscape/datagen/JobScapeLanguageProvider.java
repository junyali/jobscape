package io.github.junyali.jobscape.datagen;

import io.github.junyali.jobscape.JobScape;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class JobScapeLanguageProvider extends LanguageProvider {
	public JobScapeLanguageProvider(PackOutput output, String locale) {
		super(output, JobScape.MODID, locale);
	}

	@Override
	protected void addTranslations() {
		// Entities
		add("entity.jobscape.job_application", "Job Application");
		add("entity.jobscape.joblet", "Joblet");
		add("entity.jobscape.intern", "Intern");
		add("entity.jobscape.recruiter", "Recruiter");
		add("entity.jobscape.hr_manager", "HR Manager");

		// Items
		add("item.minecraft.potion.effect.coffee_potion", "Coffee");
		add("item.minecraft.splash_potion.effect.coffee_potion", "Instant Coffee");
		add("item.minecraft.lingering_potion.effect.coffee_potion", "Lingering Coffee");
		add("item.minecraft.tipped_arrow.effect.coffee_potion", "Arrow of Caffeine");
		add("item.jobscape.job_application_spawn_egg", "Job Application Spawn Egg");
		add("item.jobscape.joblet_spawn_egg", "Joblet Spawn Egg");
		add("item.jobscape.intern_spawn_egg", "Intern Spawn Egg");
		add("item.jobscape.recruiter_spawn_egg", "Recruiter Spawn Egg");
		add("item.jobscape.hr_manager_spawn_egg", "HR Manager Spawn Egg");

		// Effects
		add("effect.jobscape.unemployment", "Unemployed");
		add("effect.jobscape.recruitment", "Recruited");
		add("effect.jobscape.caffeinated", "Caffeinated");
		add("effect.jobscape.exhaustion", "Exhausted");
	}
}
