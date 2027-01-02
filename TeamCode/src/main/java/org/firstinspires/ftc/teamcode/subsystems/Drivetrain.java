package org.firstinspires.ftc.teamcode.subsystems;

import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.ivy.Command;
import com.pedropathing.math.Pose;
import com.pedropathing.math.Velocity;
import com.pedropathing.paths.Path;
import org.firstinspires.ftc.teamcode.base.SubsystemBase;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.pedro.red.RedFromZero;

public class Drivetrain extends SubsystemBase {

    private boolean aimed;

    private Follower follower;
    private Pose initialPose = RedFromZero.start;

    public Drivetrain(Pose initialPose) {
        if (initialPose != null) {
            this.initialPose = initialPose;
        }
        aimed = false;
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
        drive(ManualDrive.fieldCentric(0,0,0,follower.pose().heading()));
    }

    public void drive(DrivePowers powers){
        follower.manual(powers);
    }

    public Velocity getVelocity(){
        return follower.velocity();
    }

    public Pose getPosition(){
        if(follower != null){
            return follower.pose();
        }
        return Pose.zero();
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

    public boolean isAimed(){
        return aimed;
    }

    public void setAimed(boolean isAimed){
        this.aimed = isAimed;
    }


}


