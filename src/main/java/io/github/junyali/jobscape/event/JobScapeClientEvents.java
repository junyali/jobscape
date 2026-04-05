package io.github.junyali.jobscape.event;

import io.github.junyali.jobscape.JobScape;
import io.github.junyali.jobscape.potion.JobScapePotions;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;

@EventBusSubscriber(modid = JobScape.MODID, value = Dist.CLIENT)
public class JobScapeClientEvents {
}
