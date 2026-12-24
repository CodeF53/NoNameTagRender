package net.f53.nonametag.config;

import net.f53.nonametag.NoNameTag;
import net.minecraftforge.common.config.Config;

@Config(modid = NoNameTag.MODID)
@Config.LangKey("nonametag.configuration.title")
public class ModConfig {
    @Config.LangKey("nonametag.configuration.enabled")
    public static boolean enabled = true;
}
