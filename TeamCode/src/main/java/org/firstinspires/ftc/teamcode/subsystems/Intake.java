package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

import org.firstinspires.ftc.teamcode.RobotConfig;
import org.firstinspires.ftc.teamcode.base.SubsystemBase;

public class Intake extends SubsystemBase {

    private DcMotor intakeMotor, intakeMotor2;

    @Override
    public void init() {
        intakeMotor = hardwareMap.get(DcMotor.class, RobotConfig.Hardware.INTAKE);
        intakeMotor2 = hardwareMap.get(DcMotor.class, RobotConfig.Hardware.INTAKE2);

        intakeMotor2.setDirection(DcMotorSimple.Direction.REVERSE);
    }

    @Override
    public void stop(){
        intakeMotor.setPower(0);
        intakeMotor2.setPower(0);
    }

    public void run(){
        intakeMotor2.setPower(1);
    }

    public void feedToShooter(){
        intakeMotor.setPower(0.35);
    }

    public void stopFeeding(){
        intakeMotor.setPower(0);
    }

}
