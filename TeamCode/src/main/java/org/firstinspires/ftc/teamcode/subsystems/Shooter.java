/*
package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.util.Range;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;
import com.seattlesolvers.solverslib.hardware.motors.MotorGroup;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;

import org.firstinspires.ftc.teamcode.RobotConfig;
import org.firstinspires.ftc.teamcode.base.Subsystem;

import java.util.List;

public class Shooter extends Subsystem {

    private MotorEx s1, s2;
    private MotorGroup shooters;
    private ServoEx hood;

    @Override
    public void init() {
        s1 = new MotorEx(hardwareMap, RobotConfig.Hardware.SHOOTER_1);
        s2 = new MotorEx(hardwareMap, RobotConfig.Hardware.SHOOTER_2);

        shooters = new MotorGroup(s1, s2);
        shooters.setRunMode(Motor.RunMode.VelocityControl);
        shooters.setZeroPowerBehavior(Motor.ZeroPowerBehavior.FLOAT);

        shooters.setVeloCoefficients(
                RobotConfig.Shooter.shooterCoefficients.p,
                RobotConfig.Shooter.shooterCoefficients.i,
                RobotConfig.Shooter.shooterCoefficients.d
        );

        shooters.setFeedforwardCoefficients(
                0.0,
                RobotConfig.Shooter.shooterCoefficients.f
        );

        hood = new ServoEx(
                hardwareMap,
                RobotConfig.Hardware.SHOOTER_HOOD,
                0.0,
                360.0
        );
    }

    public void setRPM(double rpm) {
        shooters.set(Range.clip(
                rpm / RobotConfig.Shooter.MAX_RPM,
                0.0,
                1.0
        ));
    }

    public double getRPM() {
        List<Double> velocities = shooters.getVelocities();

        return (
                velocities.get(0) / s1.getCPR()
                        + velocities.get(1) / s2.getCPR()
        ) * 30.0;
    }

    public void setHoodAngle(double angle) {
        hood.set(Range.clip(
                angle,
                RobotConfig.Shooter.MIN_ANGLE,
                RobotConfig.Shooter.MAX_ANGLE
        ));
    }

    public double getHoodAngle() {
        return hood.get();
    }

    @Override
    public void stop() {
        shooters.stopMotor();
    }
}
*/