package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

import org.firstinspires.ftc.teamcode.RobotConfig;
import org.firstinspires.ftc.teamcode.base.SubsystemBase;

public class Intake extends SubsystemBase {

    private DcMotor intakeMotor, intakeMotor2;
    private boolean running;

    @Override
    public void init() {
        intakeMotor = hardwareMap.get(DcMotor.class, RobotConfig.Hardware.INTAKE);
        intakeMotor2 = hardwareMap.get(DcMotor.class, RobotConfig.Hardware.INTAKE2);

        intakeMotor2.setDirection(DcMotorSimple.Direction.REVERSE);
        running = false;
    }

    @Override
    public void stop(){
        intakeMotor.setPower(0);
        intakeMotor2.setPower(0);
        running = false;
    }

    public void run(){
        intakeMotor2.setPower(1);
        running = true;
    }

    public void feedToShooter(){
        intakeMotor.setPower(0.75);
    }

    public void stopFeeding(){
        intakeMotor.setPower(0);
    }

    public void reverseFeed(){
        intakeMotor.setPower(-.75);
    }

    public void outTake(){
        intakeMotor2.setPower(-1);
        running = true;
    }

    public boolean isRunning(){
        return running;
    }

}
