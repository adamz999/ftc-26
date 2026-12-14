package org.firstinspires.ftc.teamcode.opmodes.tuning;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.RobotConfig;

@Config
@TeleOp(name = "Servo Tuner")
public class ServoTuner extends LinearOpMode {

    public static volatile double POSITION = 0.5;

    @Override
    public void runOpMode() {

        Servo hood = hardwareMap.get(
                Servo.class,
                RobotConfig.Hardware.SHOOTER_HOOD
        );

        waitForStart();

        while (opModeIsActive()) {
            hood.setPosition(POSITION);

            telemetry.addData("Position", POSITION);
            telemetry.update();
        }
    }
}
