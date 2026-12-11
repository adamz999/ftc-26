package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.util.Range;

import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;
import com.seattlesolvers.solverslib.hardware.motors.MotorGroup;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;

import org.firstinspires.ftc.teamcode.RobotConfig;
import org.firstinspires.ftc.teamcode.base.SubsystemBase;

import java.util.List;

public class Shooter extends SubsystemBase {

    private DcMotor s1, s2;
    private ServoEx hood;


    @Override
    public void init() {


        s1 = hardwareMap.get(DcMotor.class, RobotConfig.Hardware.SHOOTER_1);
        s2 = hardwareMap.get(DcMotor.class, RobotConfig.Hardware.SHOOTER_1);


        hood = new ServoEx(
                hardwareMap,
                RobotConfig.Hardware.SHOOTER_HOOD,
                0.0,
                360.0
        );

    }


    public void setPower(double power) {
        s1.setPower(power);
        s2.setPower(power);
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
        s1.setPower(0);
        s2.setPower(0);
    }
}