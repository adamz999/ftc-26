package org.firstinspires.ftc.teamcode.subsystems;

import com.pedropathing.math.Pose;
import com.pedropathing.math.Velocity;
import com.pedropathing.revhub.Loggers;
import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.RobotConfig;
import org.firstinspires.ftc.teamcode.base.Kinematics;
import org.firstinspires.ftc.teamcode.base.Subsystem;

import java.util.logging.Logger;

public class Turret extends Subsystem {

    private DcMotor turretMotor;

    @Override
    public void init() {
        turretMotor = hardwareMap.get(DcMotor.class, RobotConfig.Hardware.TURRET);
    }

    double targetAngle = 0;
    double currentAngle = 0;

    // remove these after, for testing
    public void turn(Pose position, Pose target, Velocity velocity, double RPM, double theta){

        double t = Kinematics.ShooterFlightTime(position.distance(target), RPM, theta);

        // get velocity from drivetrain
        Velocity dp = velocity.scale(t);

        Pose dpPose = new Pose(
                dp.vx,
                dp.vy,
                dp.omega
        );

        Pose newPos = position.plus(dpPose);

        targetAngle = Math.atan2(target.y() - newPos.y(), target.x() - newPos.x()) - newPos.heading();

    }

    @Override
    public void periodic(){

        currentAngle = turretMotor.getCurrentPosition() * (2 * Math.PI / RobotConfig.Shooter.TPR);


    }



}
