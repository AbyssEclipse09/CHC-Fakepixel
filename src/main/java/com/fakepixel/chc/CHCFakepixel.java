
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

            // Register waypoint renderer
            MinecraftForge.EVENT_BUS.register(
                new CHCWaypoint()
            );

            // Register commands
            ClientCommandHandler.instance.registerCommand(
                new CHCCommand("chc")
            );

            ClientCommandHandler.instance.registerCommand(
                new CHCCommand("tb1")
            );

            ClientCommandHandler.instance.registerCommand(
                new CHCCommand("tb2")
            );

            ClientCommandHandler.instance.registerCommand(
                new CHCCommand("tsv")
            );

            ClientCommandHandler.instance.registerCommand(
                new CHCCommand("tsh")
            );

            ClientCommandHandler.instance.registerCommand(
                new CHCCommand("tr")
            );
        }
    }
}
