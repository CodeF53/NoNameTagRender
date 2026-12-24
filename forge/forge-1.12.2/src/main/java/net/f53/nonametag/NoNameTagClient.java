package net.f53.nonametag;

import net.f53.nonametag.config.ModConfig;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.common.config.Config;
import net.minecraftforge.common.config.ConfigManager;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;

@Mod.EventBusSubscriber(modid = NoNameTag.MODID, value = Side.CLIENT)
public class NoNameTagClient {
    @SubscribeEvent
    public static void onRenderLivingSpecialsPre(RenderLivingEvent.Specials.Pre<?> event) {
        if (ModConfig.enabled && !(event.getEntity() instanceof EntityPlayer)) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onConfigChanged(ConfigChangedEvent.OnConfigChangedEvent event) {
        if (event.getModID().equals(NoNameTag.MODID)) {
            ConfigManager.sync(NoNameTag.MODID, Config.Type.INSTANCE);
        }
    }
}
