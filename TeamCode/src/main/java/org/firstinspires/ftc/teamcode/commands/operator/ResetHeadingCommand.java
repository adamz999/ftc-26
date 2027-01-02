package org.firstinspires.ftc.teamcode.commands.operator;

import com.pedropathing.math.Pose;
import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.RobotConfig;
import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;

public class ResetHeadingCommand extends CommandBase {

    private final Drivetrain drivetrain;

    public ResetHeadingCommand(Drivetrain drivetrain) {
        this.drivetrain = drivetrain;
    }

    @Override
    public void initialize() {
    }

    @Override
    public void execute(){
        drivetrain.setPose(new Pose(drivetrain.getPosition().x(), drivetrain.getPosition().y(), Math.toRadians(180)));
    }

    @Override
    public boolean isFinished() {
        return false;
    }


    @Override
    public void end(boolean interrupted) {

    }

}
