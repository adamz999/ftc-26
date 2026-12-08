package org.firstinspires.ftc.teamcode.opmodes;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.RobotConfig;
import org.firstinspires.ftc.teamcode.base.Robot;
import org.firstinspires.ftc.teamcode.pedro.AutoPaths;
import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;

// use turret??
@Autonomous(
        name = "Red Auto",
        preselectTeleOp = "Red Tele Op"
)
public class RedAuto extends Robot {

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
                // shoot 4 pollen first
                // drop arm
                // activate intake
                drivetrain.followPath(AutoPaths.leaveHive1()),

                // drive slower
                drivetrain.followPath(AutoPaths.intakeFlower1()),
                drivetrain.followPath(AutoPaths.reverseFlower1()),

                // arm back up
                drivetrain.followPath(AutoPaths.driveHive2()),

                // shoot 4 pollen first
                // drop arm
                // activate intake
                drivetrain.followPath(AutoPaths.leaveHive2()),

                // drive slower
                drivetrain.followPath(AutoPaths.intakeFlower2()),
                drivetrain.followPath(AutoPaths.reverseFlower2()),

                // arm back up
                drivetrain.followPath(AutoPaths.driveHive2Shoot()),

                // shoot 4 pollen first
                // disable all
                drivetrain.followPath(AutoPaths.park())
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
