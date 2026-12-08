
package org.firstinspires.ftc.teamcode.subsystems;

import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.ivy.Command;
import com.pedropathing.math.Pose;
import com.pedropathing.math.Velocity;
import com.pedropathing.paths.Path;
import org.firstinspires.ftc.teamcode.base.Subsystem;
import org.firstinspires.ftc.teamcode.pedro.AutoPaths;
import org.firstinspires.ftc.teamcode.pedro.Constants;

public class Drivetrain extends Subsystem {

    private Follower follower;
    private Pose initialPose = AutoPaths.start;

    public Drivetrain(Pose initialPose) {
        if (initialPose != null) {
            this.initialPose = initialPose;
        }
    }

    @Override
    public void init() {
        follower = Constants.create(hardwareMap);
        follower.setPose(initialPose);
        follower.update();
    }

    @Override
    public void periodic(){
        if (follower != null) {
            follower.update();
        }
    }

    @Override
    public void stop(){
        drive(0,0,0);
    }

    public void drive(double forward, double strafe, double rotate){

        DrivePowers powers = ManualDrive.fieldCentric(
                forward,
                strafe,
                rotate,
                follower.pose().heading()
        );

        follower.manual(powers);
    }

    public Velocity getVelocity(){
        return follower.velocity();
    }

    public Pose getPosition(){
        return follower.pose();
    }

    public void setPose(Pose pose){
        follower.setPose(pose);
    }

    public Follower getFollower() {
        return follower;
    }

    public Command followPath(Path path) {
        return follow(follower, path);
    }


}

