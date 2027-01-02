package org.firstinspires.ftc.teamcode.commands.driver;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.RobotConfig;

@Config
public class RampCommand extends CommandBase {
    public static volatile double Position = 0.5;

    private Servo rampServo, rampServo2;

    public RampCommand(HardwareMap hw) {

        rampServo = hw.get(Servo.class, RobotConfig.Hardware.RAMP);
        rampServo2 = hw.get(Servo.class, RobotConfig.Hardware.RAMP2);

    }

    @Override
    public void initialize() {
    }

    @Override
    public void execute(){
        rampServo.setPosition(Position);
        rampServo2.setPosition(Position);
    }

    @Override
    public boolean isFinished() {
        return false;
    }


    @Override
    public void end(boolean interrupted) {
    }

}
