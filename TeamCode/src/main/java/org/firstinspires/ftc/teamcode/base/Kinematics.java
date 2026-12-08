package org.firstinspires.ftc.teamcode.base;

import org.firstinspires.ftc.teamcode.RobotConfig;

public final class Kinematics {

    private Kinematics(){}

    public static double ShooterFlightTime(double xInches, double rpm, double theta) {
        if (rpm <= 1e-3 || Math.abs(Math.cos(Math.toRadians(theta))) <= 1e-3) {
            return 0.0;
        }
        return (30.0 * xInches) / (Math.PI * rpm * RobotConfig.Shooter.FLYWHEEL_RADIUS_INCHES * Math.cos(Math.toRadians(theta)));
    }


}
