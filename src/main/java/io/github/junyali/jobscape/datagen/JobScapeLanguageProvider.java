package io.github.junyali.jobscape.datagen;

import io.github.junyali.jobscape.JobScape;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class JobScapeLanguageProvider extends LanguageProvider {
	private static final String[] POTION_NUMERALS = {"", "I", "II", "III", "IV", "V"};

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
		add("item.minecraft.potion.effect.coffee_0", "Coffee");
		add("item.minecraft.splash_potion.effect.coffee_0", "Instant Coffee");
		add("item.minecraft.lingering_potion.effect.coffee_0", "Lingering Coffee");
		add("item.minecraft.tipped_arrow.effect.coffee_0", "Arrow of Caffeine");
		for (int i = 1; i <= 4; i++) {
			String numeral = POTION_NUMERALS[i + 1];
			add("item.minecraft.potion.effect.coffee_" + i, "Coffee Type " + numeral);
			add("item.minecraft.splash_potion.effect.coffee_" + i, "Instant Coffee Type " + numeral);
			add("item.minecraft.lingering_potion.effect.coffee_" + i, "Lingering Coffee Type " + numeral);
			add("item.minecraft.tipped_arrow.effect.coffee_" + i, "Arrow of Type " + numeral + " Caffeine");
		}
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
