package org.firstinspires.ftc.teamcode.opmodes;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.sequential;

import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.RobotConfig;
import org.firstinspires.ftc.teamcode.base.Robot;
import org.firstinspires.ftc.teamcode.pedro.red.AutoPaths;
import org.firstinspires.ftc.teamcode.pedro.red.RedFromZero;

// use turret??
@Autonomous(
        name = "Red Auto",
        preselectTeleOp = "Red Tele Op"
)
public class RedAutoCMD extends Robot {

    @Override
    public void initialize() {
        Scheduler.reset();
        initSubsystems(AutoPaths.start);
    }

    @Override
    public void onStart(){
        schedule(autoRoutine());
    }

    @Override
    public void onStop(){
        RobotConfig.lastPose = drivetrain.getPosition();
    }

    private Command autoRoutine() {
        return sequential(
                drivetrain.followPath(RedFromZero.path1()),
                drivetrain.followPath(RedFromZero.path2()),
                drivetrain.followPath(RedFromZero.path3()),
                drivetrain.followPath(RedFromZero.path4())
        );
    }
    @Override
    public void periodic() {
        drivetrain.periodic();
        Scheduler.execute();

        telemetry.addData("X", drivetrain.getPosition().x());
        telemetry.addData("Y", drivetrain.getPosition().y());
        telemetry.addData("Heading", Math.toDegrees(drivetrain.getPosition().heading()));
        telemetry.addData("Follower Mode", drivetrain.getFollower().mode());
        telemetry.update();
    }
}
