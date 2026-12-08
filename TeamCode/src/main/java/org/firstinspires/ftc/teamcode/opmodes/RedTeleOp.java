package org.firstinspires.ftc.teamcode.opmodes;

import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.RobotConfig;
import org.firstinspires.ftc.teamcode.base.Robot;
import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;

@TeleOp(name = "Red Tele Op")
public class RedTeleOp extends Robot {

    @Override
    public void initialize() {
        initSubsystems(
                RobotConfig.lastPose != null ? RobotConfig.lastPose : new Pose(0,0,0)
        );
    }

    @Override
    public void periodic(){
        drivetrain.periodic();

        drivetrain.drive(
                -gamepad1.left_stick_y,
                gamepad1.left_stick_x,
                gamepad1.right_stick_x
        );

        // wrapping
//        turret.turn(
//                drivetrain.getPosition(),
//                null,
//                drivetrain.getVelocity(),
//                shooter.getRPM(),
//                shooter.getHoodAngle()
//        );





    }

}
