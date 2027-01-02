package org.firstinspires.ftc.teamcode.commands.operator;

import com.pedropathing.math.Pose;
import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.RobotConfig;
import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;

public class ResetPoseCommand extends CommandBase {

    private final Drivetrain drivetrain;
    private final RobotConfig.Alliance alliance;

    public ResetPoseCommand(Drivetrain drivetrain, RobotConfig.Alliance alliance) {
        this.drivetrain = drivetrain;
        this.alliance = alliance;
    }

    @Override
    public void initialize() {
    }

    @Override
    public void execute(){
        if(alliance == RobotConfig.Alliance.RED){
            drivetrain.setPose(new Pose(0, 0, drivetrain.getPosition().heading()));
        }
        else{
            drivetrain.setPose(new Pose(141.5, 141.5, drivetrain.getPosition().heading()));
        }
    }

    @Override
    public boolean isFinished() {
        return false;
    }


    @Override
    public void end(boolean interrupted) {

    }

}
