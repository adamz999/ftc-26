
package org.firstinspires.ftc.teamcode.opmodes;

import com.acmerobotics.dashboard.FtcDashboard;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.subsystems.Shooter;


;

@TeleOp(name = "Shooter Tune")
public class shooterTune extends LinearOpMode {

    private Shooter shooter;

    private double power = 0;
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
                    power += .01;
                }

                if (gamepad1.dpadDownWasPressed()) {
                    power -= .01;
                }

                if (gamepad1.dpadRightWasPressed()) {
                    hoodAngle += 15;
                }

                if (gamepad1.dpadLeftWasPressed()) {
                    hoodAngle -= 15;
                }

                shooter.setPower(power);
                shooter.setHoodAngle(hoodAngle);

                telemetry.addData("Enabled: ", FtcDashboard.getInstance().isEnabled());

                // Telemetry
                telemetry.addData("Power", power);
                telemetry.addData("Hood angle", hoodAngle);

                telemetry.update();

                idle();
            }

        } finally {
            shooter.stop();
        }
    }
}
