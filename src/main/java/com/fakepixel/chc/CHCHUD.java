
package com.fakepixel.chc;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class CHCHUD {

    public static int hudX = 10;
    public static int hudY = 10;
    public static boolean enabled = true;

    @SubscribeEvent
    public void onRenderHUD(RenderGameOverlayEvent.Text event) {

        if (!enabled) return;

        Minecraft mc = Minecraft.getMinecraft();

        if (mc.thePlayer == null || mc.theWorld == null) return;

        FontRenderer font = mc.fontRendererObj;

        int x = hudX;
        int y = hudY;

        font.drawStringWithShadow(
            "§bCHC [Fakepixel] §f2.0",
            x, y, 0xFFFFFF
        );

        y += 12;

        font.drawStringWithShadow(
            "§7First: " + (CHCState.first == null
                ? "§cNot saved"
                : CHCState.first.bearingSet
                    ? "§aReady"
                    : "§eBearing needed"),
            x, y, 0xFFFFFF
        );

        y += 12;

        font.drawStringWithShadow(
            "§7Second: " + (CHCState.second == null
                ? "§cNot saved"
                : CHCState.second.bearingSet
                    ? "§aReady"
                    : "§eBearing needed"),
            x, y, 0xFFFFFF
        );

        y += 12;

        if (CHCState.result != null) {

            double dx = CHCState.result.x - mc.thePlayer.posX;
            double dz = CHCState.result.z - mc.thePlayer.posZ;

            double distance = Math.sqrt(dx * dx + dz * dz);

            font.drawStringWithShadow(
                String.format(
                    "§aGuess X: %.1f",
                    CHCState.result.x
                ),
                x, y, 0xFFFFFF
            );

            y += 12;

            font.drawStringWithShadow(
                String.format(
                    "§aGuess Z: %.1f",
                    CHCState.result.z
                ),
                x, y, 0xFFFFFF
            );

            y += 12;

            font.drawStringWithShadow(
                String.format(
                    "§eDistance: %.1f blocks",
                    distance
                ),
                x, y, 0xFFFFFF
            );

            y += 12;

            font.drawStringWithShadow(
                String.format(
                    "§bCrossing angle: %.1f°",
                    CHCState.result.crossingAngle
                ),
                x, y, 0xFFFFFF
            );

        } else {

            font.drawStringWithShadow(
                "§7No guess calculated",
                x, y, 0xFFFFFF
            );
        }
    }
}
