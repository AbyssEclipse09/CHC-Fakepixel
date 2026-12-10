
package com.fakepixel.chc;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.client.ClientCommandHandler;
import net.minecraftforge.common.MinecraftForge;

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

        if (event.getSide() == Side.CLIENT) {

            MinecraftForge.EVENT_BUS.register(new CHCWaypoint());
            MinecraftForge.EVENT_BUS.register(new CHCHUD());

            String[] commands = {
                "chc", "tb1", "tb2", "tsv", "tsh", "tr"
            };

            for (String command : commands) {
                ClientCommandHandler.instance.registerCommand(
                    new CHCCommand(command)
                );
            }
        }
    }
}
