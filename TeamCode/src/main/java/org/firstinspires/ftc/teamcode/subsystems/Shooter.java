
package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.util.Range;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;

import org.firstinspires.ftc.teamcode.RobotConfig;
import org.firstinspires.ftc.teamcode.base.SubsystemBase;

public class Shooter extends SubsystemBase {

    private DcMotorEx s1, s2;
    private ServoEx hood;

    private double targetRPM;

    @Override
    public void init() {

        s1 = hardwareMap.get(DcMotorEx.class, RobotConfig.Hardware.SHOOTER_1);
        s2 = hardwareMap.get(DcMotorEx.class, RobotConfig.Hardware.SHOOTER_2);

        hood = new ServoEx(
                hardwareMap,
                RobotConfig.Hardware.SHOOTER_HOOD,
                0.0,
                360.0
        );
    }

    public void setRPM(double rpm) {

        targetRPM = rpm;

        double tps = (rpm * RobotConfig.Shooter.SHOOTER_TPR) / 60.0;

        s1.setVelocity(tps);
        s2.setVelocity(tps);
    }

    public double getRPM() {
        double avgTps = (s1.getVelocity() + s2.getVelocity()) / 2.0;
        return (avgTps * 60.0) / RobotConfig.Shooter.SHOOTER_TPR;
    }

    public double getTargetRPM() {
        return targetRPM;
    }

    public boolean isReady(double tolerance) {
        return Math.abs(getRPM() - targetRPM) <= tolerance;
    }

    public void setHoodAngle(double angle) {
        hood.set(Range.clip(
                angle,
                RobotConfig.Shooter.MIN_ANGLE,
                RobotConfig.Shooter.MAX_ANGLE
        ));
    }

    public double getHoodAngle() {
        return hood.get() * 360.0;
    }

    @Override
    public void stop() {
        targetRPM = 0;

        s1.setPower(0);
        s2.setPower(0);
    }
}
