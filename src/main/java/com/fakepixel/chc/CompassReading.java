
package com.fakepixel.chc;

public class CompassReading {

    public final double x;
    public final double z;
    public double bearingYaw;
    public boolean bearingSet;

    public CompassReading(double x, double z) {
        this.x = x;
        this.z = z;
        this.bearingYaw = 0.0;
        this.bearingSet = false;
    }

    public void setBearing(double yaw) {
        this.bearingYaw = normalizeYaw(yaw);
        this.bearingSet = true;
    }

    private double normalizeYaw(double yaw) {
        yaw %= 360.0;

        if (yaw > 180.0) {
            yaw -= 360.0;
        }

        if (yaw < -180.0) {
            yaw += 360.0;
        }

        return yaw;
    }
}
