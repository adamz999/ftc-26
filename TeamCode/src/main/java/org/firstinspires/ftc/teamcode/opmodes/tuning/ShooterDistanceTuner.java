
package org.firstinspires.ftc.teamcode.opmodes.tuning;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.subsystems.Shooter;

@Config
@TeleOp(name = "Shooter Distance Tuner")
public class ShooterDistanceTuner extends LinearOpMode {

    private Shooter shooter;

    public static volatile double RPM = 0;
    public static volatile double HOOD_ANGLE = .5;
    public static volatile double RPM_TOLERANCE = 50;

    @Override
    public void runOpMode() throws InterruptedException {

        telemetry = new MultipleTelemetry(
                telemetry,
                FtcDashboard.getInstance().getTelemetry()
        );

        shooter = new Shooter();
        shooter.setHardwareMap(hardwareMap);
        shooter.init();

        telemetry.addLine("Shooter initialized");
        telemetry.update();

        waitForStart();

        try {
            while (opModeIsActive()) {

                shooter.setRPM(RPM);
                shooter.setHoodAngle(HOOD_ANGLE);

                telemetry.addData("Target RPM", RPM);
                telemetry.addData("Actual RPM", shooter.getRPM());
                telemetry.addData("RPM Error", RPM - shooter.getRPM());

                telemetry.addData("Hood Angle", HOOD_ANGLE);

                telemetry.addData("Ready", shooter.isReady(RPM_TOLERANCE));

                telemetry.update();

                idle();
            }
        } finally {
            shooter.stop();
        }
    }
}
