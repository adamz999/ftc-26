package org.firstinspires.ftc.teamcode.opmodes;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;
import com.seattlesolvers.solverslib.command.CommandScheduler;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;
import org.firstinspires.ftc.teamcode.RobotConfig;
import org.firstinspires.ftc.teamcode.base.Robot;
import org.firstinspires.ftc.teamcode.commands.DriveCommand;
import org.firstinspires.ftc.teamcode.commands.IntakeCommand;
import org.firstinspires.ftc.teamcode.commands.RampCommand;
import org.firstinspires.ftc.teamcode.commands.ShootCommand;
import org.firstinspires.ftc.teamcode.subsystems.Tracking;

@TeleOp(name = "Red Tele Op")
public class RedTeleOpCMD extends Robot {

    private GamepadEx driver, operator;
    private Servo servo;
    private final RobotConfig.Alliance alliance = RobotConfig.Alliance.RED;

    @Override
    public void initialize() {
        initSubsystems(
                RobotConfig.lastPose != null ? RobotConfig.lastPose : new Pose(0,0,Math.toRadians(180))
        );

        configureGamepads();
        configureBindings();
        configureDefaultCommands();
        servo =  hardwareMap.get(Servo.class, "rampServo");

        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());


    }

    Pose target = Pose.zero();


    @Override
    public void periodic(){
        drivetrain.periodic();
        target = Tracking.GetTarget(alliance, drivetrain.getPosition());


        telemetry.addData("Target: ", target);
        telemetry.addData("Position: ", drivetrain.getPosition());
        telemetry.addData("RPM: ", shooter.getRPM());
        telemetry.addData("Hood Position:", shooter.getHoodAngle());
        telemetry.addData("Distance:", drivetrain.getPosition().distance(target));

        telemetry.update();
    }

    public void configureDefaultCommands(){
        CommandScheduler.getInstance().setDefaultCommand(
                drivetrain,
                new DriveCommand(
                        drivetrain,
                        () -> ManualDrive.fieldCentric(
                                -driver.getLeftY(),
                                -driver.getLeftX(),
                                -driver.getRightX(),
                                -drivetrain.getPosition().heading(),
                                Math.PI / 2
                        )
                )
        );
    }

    public void configureBindings(){
        operator.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER)
                .toggleWhenPressed(new IntakeCommand(intake));

        operator.getGamepadButton(GamepadKeys.Button.RIGHT_BUMPER)
                .toggleWhenPressed(new ShootCommand(
                        shooter,
                        drivetrain,
                        intake,
                        () -> target
                ));



//        driver.getGamepadButton(GamepadKeys.Button.B)
//               .toggleWhenPressed(new RampCommand(hardwareMap));


    }

    public void configureGamepads(){
        driver = new GamepadEx(gamepad1);
        operator = new GamepadEx(gamepad2);
    }

}
