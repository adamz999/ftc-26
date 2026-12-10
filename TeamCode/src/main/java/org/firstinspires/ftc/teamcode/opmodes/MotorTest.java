package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;

@TeleOp(name = "Motor Test")
public class MotorTest extends LinearOpMode {
    @Override
    public void runOpMode() {
        DcMotorEx a = hardwareMap.get(DcMotorEx.class, "shooter1");
        DcMotorEx b = hardwareMap.get(DcMotorEx.class, "shooter2");

        a.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        b.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        waitForStart();
        while (opModeIsActive()) {
            double p = gamepad1.right_trigger;
            a.setPower(.5);
            b.setPower(.5);


            telemetry.addData("power", p);
            telemetry.addData("a vel (ticks/s)", a.getVelocity());
            telemetry.addData("b vel (ticks/s)", b.getVelocity());
            telemetry.addData("a type ticks/rev", a.getMotorType().getTicksPerRev());
            telemetry.addData("a type max RPM", a.getMotorType().getMaxRPM());
            telemetry.addData("a current: ", a.getCurrent(CurrentUnit.AMPS));
            telemetry.addData("b current: ", b.getCurrent(CurrentUnit.AMPS));
            telemetry.update();
        }
    }
}