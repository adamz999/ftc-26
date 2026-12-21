package org.firstinspires.ftc.teamcode.commands;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.RobotConfig;
import org.firstinspires.ftc.teamcode.subsystems.Intake;

public class RampCommand extends CommandBase {

    private Servo rampServo;

    public RampCommand(HardwareMap hw) {

        rampServo = hw.get(Servo.class, RobotConfig.Hardware.RAMP);
    }

    @Override
    public void initialize() {
    }

    @Override
    public void execute(){
        rampServo.setPosition(0.45);
    }

    @Override
    public boolean isFinished() {
        return false;
    }



    @Override
    public void end(boolean interrupted) {
        rampServo.setPosition(.6);
    }

}
