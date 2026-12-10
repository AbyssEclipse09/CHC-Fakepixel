
package com.fakepixel.chc;

public final class Triangulation {

    private Triangulation() {}

    public static class Result {
        public final double x;
        public final double z;
        public final double firstDistance;
        public final double secondDistance;
        public final double crossingAngle;

        public Result(double x, double z, double firstDistance,
                      double secondDistance, double crossingAngle) {
            this.x = x;
            this.z = z;
            this.firstDistance = firstDistance;
            this.secondDistance = secondDistance;
            this.crossingAngle = crossingAngle;
        }
    }

    public static Result calculate(CompassReading a, CompassReading b) {

        if (a == null || b == null ||
            !a.bearingSet || !b.bearingSet) {
            return null;
        }

        double aRad = Math.toRadians(a.bearingYaw);
        double bRad = Math.toRadians(b.bearingYaw);

        double ax = -Math.sin(aRad);
        double az = Math.cos(aRad);

        double bx = -Math.sin(bRad);
        double bz = Math.cos(bRad);

        double dx = b.x - a.x;
        double dz = b.z - a.z;

        double cross = ax * bz - az * bx;

        if (Math.abs(cross) < 0.01) {
            return null;
        }

        double t = (dx * bz - dz * bx) / cross;
        double u = (dx * az - dz * ax) / cross;

        if (t <= 0 || u <= 0) {
            return null;
        }

        double angle = Math.toDegrees(
            Math.acos(Math.max(-1.0, Math.min(1.0,
                ax * bx + az * bz)))
        );

        if (angle > 90.0) {
            angle = 180.0 - angle;
        }

        return new Result(
            a.x + t * ax,
            a.z + t * az,
            t,
            u,
            angle
        );
    }
}
