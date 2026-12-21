package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.RobotConfig;
import org.firstinspires.ftc.teamcode.base.SubsystemBase;

public class Intake extends SubsystemBase {

    private DcMotor intakeMotor;

    @Override
    public void init() {
        intakeMotor = hardwareMap.get(DcMotor.class, RobotConfig.Hardware.INTAKE);
    }

    @Override
    public void stop(){
        intakeMotor.setPower(0);
    }

    public void run(){
        intakeMotor.setPower(1);
    }

}
