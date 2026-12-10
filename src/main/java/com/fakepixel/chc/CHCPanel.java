
package com.fakepixel.chc;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

import java.io.IOException;

public class CHCPanel extends GuiScreen {

    private GuiButton hudToggle;
    private GuiButton hudLeft;
    private GuiButton hudRight;
    private GuiButton hudUp;
    private GuiButton hudDown;
    private GuiButton beamToggle;
    private GuiButton closeButton;

    @Override
    public void initGui() {

        int center = this.width / 2;
        int top = this.height / 4;

        buttonList.clear();

        hudToggle = new GuiButton(
            0, center - 100, top, 200, 20,
            "HUD: " + (CHCHUD.enabled ? "ON" : "OFF")
        );

        hudLeft = new GuiButton(1, center - 100, top + 25, 45, 20, "Left");
        hudRight = new GuiButton(2, center + 55, top + 25, 45, 20, "Right");
        hudUp = new GuiButton(3, center - 22, top + 25, 45, 20, "Up");
        hudDown = new GuiButton(4, center - 22, top + 50, 45, 20, "Down");

        beamToggle = new GuiButton(
            5, center - 100, top + 80, 200, 20,
            "Beacon: " + (CHCWaypoint.enabled ? "ON" : "OFF")
        );

        closeButton = new GuiButton(
            6, center - 100, top + 110, 200, 20, "Close"
        );

        buttonList.add(hudToggle);
        buttonList.add(hudLeft);
        buttonList.add(hudRight);
        buttonList.add(hudUp);
        buttonList.add(hudDown);
        buttonList.add(beamToggle);
        buttonList.add(closeButton);
    }

    @Override
    protected void actionPerformed(GuiButton button) {

        switch (button.id) {

            case 0:
                CHCHUD.enabled = !CHCHUD.enabled;
                hudToggle.displayString =
                    "HUD: " + (CHCHUD.enabled ? "ON" : "OFF");
                break;

            case 1:
                CHCHUD.hudX = Math.max(0, CHCHUD.hudX - 10);
                break;

            case 2:
                CHCHUD.hudX = Math.min(width - 100, CHCHUD.hudX + 10);
                break;

            case 3:
                CHCHUD.hudY = Math.max(0, CHCHUD.hudY - 10);
                break;

            case 4:
                CHCHUD.hudY = Math.min(height - 30, CHCHUD.hudY + 10);
                break;

            case 5:
                CHCWaypoint.enabled = !CHCWaypoint.enabled;
                beamToggle.displayString =
                    "Beacon: " + (CHCWaypoint.enabled ? "ON" : "OFF");
                break;

            case 6:
                Minecraft.getMinecraft().displayGuiScreen(null);
                break;
        }
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {

        drawDefaultBackground();

        drawCenteredString(
            fontRendererObj,
            "CHC [Fakepixel] Settings",
            width / 2,
            height / 4 - 25,
            0x55FFFF
        );

        drawCenteredString(
            fontRendererObj,
            "HUD position controls",
            width / 2,
            height / 4 + 5,
            0xFFFFFF
        );

        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
}
