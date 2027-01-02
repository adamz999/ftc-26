package org.firstinspires.ftc.teamcode.commands.operator;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.RobotConfig;
import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.subsystems.Intake;

public class OuttakeCommand extends CommandBase {
    private Intake intake;

    public OuttakeCommand(Intake intake) {
        this.intake = intake;
        addRequirements(intake);
    }

    @Override
    public void initialize() {
    }

    @Override
    public void execute(){
        if(!intake.isRunning()){
            intake.outTake();
            intake.reverseFeed();
        }
    }

    @Override
    public boolean isFinished() {
        return false;
    }


    @Override
    public void end(boolean interrupted) {
        intake.stop();
    }

}
