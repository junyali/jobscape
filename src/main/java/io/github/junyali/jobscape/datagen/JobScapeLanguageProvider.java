package io.github.junyali.jobscape.datagen;

import io.github.junyali.jobscape.JobScape;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class JobScapeLanguageProvider extends LanguageProvider {
	public JobScapeLanguageProvider(PackOutput output, String locale) {
		super(output, JobScape.MODID, locale);
	}
}
