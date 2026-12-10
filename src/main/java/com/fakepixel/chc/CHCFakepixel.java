
package com.fakepixel.chc;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;

@Mod(
    modid = CHCFakepixel.MODID,
    name = CHCFakepixel.NAME,
    version = CHCFakepixel.VERSION,
    acceptedMinecraftVersions = "[1.8.9]"
)
public class CHCFakepixel {

    public static final String MODID = "chcfakepixel";
    public static final String NAME = "CHC [Fakepixel]";
    public static final String VERSION = "2.0.0";

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        // Commands and client features will be registered in later steps.
    }
}
