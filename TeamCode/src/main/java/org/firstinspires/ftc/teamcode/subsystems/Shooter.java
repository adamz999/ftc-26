package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.util.Range;

import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;
import com.seattlesolvers.solverslib.hardware.motors.MotorGroup;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;

import org.firstinspires.ftc.teamcode.RobotConfig;
import org.firstinspires.ftc.teamcode.ShooterTuning;
import org.firstinspires.ftc.teamcode.base.SubsystemBase;

import java.util.List;

public class Shooter extends SubsystemBase {

    private MotorEx s1, s2;
    private MotorGroup shooters;
    private ServoEx hood;

    private double lastP = Double.NaN;
    private double lastI = Double.NaN;
    private double lastD = Double.NaN;
    private double lastF = Double.NaN;

    @Override
    public void init() {

        s1 = new MotorEx(
                hardwareMap,
                RobotConfig.Hardware.SHOOTER_1
        );

        s2 = new MotorEx(
                hardwareMap,
                RobotConfig.Hardware.SHOOTER_2
        );

        s1.setInverted(true);
        s2.setInverted(false);

        shooters = new MotorGroup(s1, s2);

        shooters.setRunMode(Motor.RunMode.VelocityControl);

        shooters.setZeroPowerBehavior(
                Motor.ZeroPowerBehavior.FLOAT
        );

        hood = new ServoEx(
                hardwareMap,
                RobotConfig.Hardware.SHOOTER_HOOD,
                0.0,
                360.0
        );

        updatePID();
    }

    // Automatically detects Dashboard PIDF changes
    public void updatePID() {

        if (lastP != ShooterTuning.P ||
                lastI != ShooterTuning.I ||
                lastD != ShooterTuning.D) {

            shooters.setVeloCoefficients(
                    ShooterTuning.P,
                    ShooterTuning.I,
                    ShooterTuning.D
            );

            lastP = ShooterTuning.P;
            lastI = ShooterTuning.I;
            lastD = ShooterTuning.D;
        }

        if (lastF != ShooterTuning.F) {

            shooters.setFeedforwardCoefficients(
                    0.0,
                    ShooterTuning.F
            );

            lastF = ShooterTuning.F;
        }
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

        double rpm1 =
                velocities.get(0) / s1.getCPR() * 60.0;

        double rpm2 =
                velocities.get(1) / s2.getCPR() * 60.0;

        return (rpm1 + rpm2) / 2.0;
    }

    public boolean isReady(double targetRPM) {
        return Math.abs(getRPM() - targetRPM) < 100;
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
        if (shooters != null) {
            shooters.stopMotor();
        }
    }
}