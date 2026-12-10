
package org.firstinspires.ftc.teamcode.opmodes;

import com.acmerobotics.dashboard.FtcDashboard;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.ShooterTuning;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;

@TeleOp(name = "Shooter Tune")
public class shooterTune extends LinearOpMode {

    private Shooter shooter;

    private double rpm = 0;
    private double hoodAngle = 0;

    @Override
    public void runOpMode() throws InterruptedException {

        shooter = new Shooter();
        shooter.setHardwareMap(hardwareMap);
        shooter.init();

        telemetry.addLine("Shooter initialized");
        telemetry.update();

        waitForStart();


        try {

            while (opModeIsActive()) {

                if (gamepad1.dpadUpWasPressed()) {
                    rpm += 50;
                }

                if (gamepad1.dpadDownWasPressed()) {
                    rpm -= 50;
                }

                if (gamepad1.dpadRightWasPressed()) {
                    hoodAngle += 15;
                }

                if (gamepad1.dpadLeftWasPressed()) {
                    hoodAngle -= 15;
                }

                // Apply Dashboard changes
                shooter.updatePID();

                // Apply shooter targets
                shooter.setRPM(rpm);
                shooter.setHoodAngle(hoodAngle);

                // Telemetry
                telemetry.addData("Target RPM", rpm);
                telemetry.addData("Actual RPM", shooter.getRPM());

                telemetry.addData("Hood Angle", shooter.getHoodAngle());

                telemetry.addLine("--- PIDF ---");
                telemetry.addData("P", ShooterTuning.P);
                telemetry.addData("I", ShooterTuning.I);
                telemetry.addData("D", ShooterTuning.D);
                telemetry.addData("F", ShooterTuning.F);

                telemetry.addData(
                        "Shooter Ready",
                        shooter.isReady(rpm)
                );

                telemetry.update();

                idle();
            }

        } finally {
            shooter.stop();
        }
    }
}
