
package com.fakepixel.chc;

import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;

public class CHCState {

    public static CompassReading first;
    public static CompassReading second;

    public static Triangulation.Result result;

    public static void saveFirst() {
        EntityPlayer player = Minecraft.getMinecraft().thePlayer;
        if (player == null) return;

        first = new CompassReading(
            player.posX,
            player.posZ
        );

        result = null;
    }

    public static void saveSecond() {
        EntityPlayer player = Minecraft.getMinecraft().thePlayer;
        if (player == null) return;

        second = new CompassReading(
            player.posX,
            player.posZ
        );

        result = null;
    }

    public static boolean setFirstBearing(double yaw) {
        if (first == null) return false;

        first.setBearing(yaw);
        result = null;
        return true;
    }

    public static boolean setSecondBearing(double yaw) {
        if (second == null) return false;

        second.setBearing(yaw);
        result = null;
        return true;
    }

    public static boolean solve() {
        result = Triangulation.calculate(first, second);
        return result != null;
    }

    public static void reset() {
        first = null;
        second = null;
        result = null;
    }
}
