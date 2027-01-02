package org.firstinspires.ftc.teamcode.subsystems;

import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.util.Range;

import com.seattlesolvers.solverslib.hardware.servos.ServoEx;

import org.firstinspires.ftc.teamcode.RobotConfig;
import org.firstinspires.ftc.teamcode.base.SubsystemBase;

public class Shooter extends SubsystemBase {

    private DcMotorEx s1, s2;
    private ServoEx hood;
    private boolean shooting;

    @Override
    public void init() {

        s1 = hardwareMap.get(DcMotorEx.class, RobotConfig.Hardware.SHOOTER_1);
        s2 = hardwareMap.get(DcMotorEx.class, RobotConfig.Hardware.SHOOTER_2);

        s1.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        s2.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);

        hood = new ServoEx(
                hardwareMap,
                RobotConfig.Hardware.SHOOTER_HOOD,
                0.0,
                1.0
        );

        shooting = false;
    }

    double targetRPM = 0;

    public void setRPM(double rpm) {

        rpm = Range.clip(rpm, 0, RobotConfig.Shooter.MAX_RPM);
        targetRPM = rpm;

        double ticksPerSecond = (rpm * RobotConfig.Shooter.TPR) / 60.0;

        s1.setVelocity(ticksPerSecond);
        s2.setVelocity(ticksPerSecond);
        shooting = true;
    }

    public void setPower(double power){
        s1.setPower(power);
        s2.setPower(power);
    }

    public boolean isReady(){
        return Math.abs(getRPM() - targetRPM) < 175;
    }

    public boolean isShooting(){
        return shooting;
    }


    public double getRPM() {
        return (s1.getVelocity() / RobotConfig.Shooter.TPR) * 60.0;
    }

    public void setHoodAngle(double position) {
        hood.set(Range.clip(position, 0.0, 1.0));
    }

    public double getHoodAngle() {
        return hood.get();
    }

    @Override
    public void stop() {
        s1.setVelocity(0);
        s2.setVelocity(0);
        shooting = false;
    }
}