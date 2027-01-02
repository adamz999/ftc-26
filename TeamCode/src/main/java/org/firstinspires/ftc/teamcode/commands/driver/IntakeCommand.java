package org.firstinspires.ftc.teamcode.commands.driver;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.subsystems.Intake;

public class IntakeCommand extends CommandBase {

    private Intake intake;

    public IntakeCommand(Intake intake) {

        this.intake = intake;
        addRequirements(intake);
    }

    @Override
    public void initialize() {
    }

    @Override
    public void execute(){
        if(!intake.isRunning()){
            intake.run();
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
