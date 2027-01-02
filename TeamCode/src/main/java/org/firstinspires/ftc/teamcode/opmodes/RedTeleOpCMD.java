package org.firstinspires.ftc.teamcode.opmodes;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.command.CommandScheduler;
import com.seattlesolvers.solverslib.command.button.Trigger;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;
import org.firstinspires.ftc.teamcode.RobotConfig;
import org.firstinspires.ftc.teamcode.base.Robot;
import org.firstinspires.ftc.teamcode.commands.driver.DriveCommand;
import org.firstinspires.ftc.teamcode.commands.driver.IntakeCommand;
import org.firstinspires.ftc.teamcode.commands.driver.RampCommand;
import org.firstinspires.ftc.teamcode.commands.driver.ShootCommand;
import org.firstinspires.ftc.teamcode.commands.operator.OuttakeCommand;
import org.firstinspires.ftc.teamcode.commands.operator.ResetHeadingCommand;
import org.firstinspires.ftc.teamcode.commands.operator.ResetPoseCommand;
import org.firstinspires.ftc.teamcode.subsystems.Tracking;

@TeleOp(name = "Red Tele Op")
public class RedTeleOpCMD extends Robot {

    private GamepadEx driver, operator;
    private final RobotConfig.Alliance alliance = RobotConfig.Alliance.RED;

    @Override
    public void initialize() {

        initSubsystems(
                RobotConfig.lastPose != null ? RobotConfig.lastPose : new Pose(0,0,Math.toRadians(180))
        );

        configureGamepads();
        configureBindings();
        configureDefaultCommands();
        configureTelemetry();

    }

    Pose target = Pose.zero();

    @Override
    public void periodic(){
        drivetrain.periodic();
        target = Tracking.getTarget(alliance, drivetrain.getPosition());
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
                                RobotConfig.Drivetrain.RED_HEADING_OFFSET
                        ),
                        () -> target,
                        () -> shooter.isShooting()
                )
        );
    }

    public void configureBindings(){
        new Trigger(() -> driver.getTrigger(GamepadKeys.Trigger.LEFT_TRIGGER) > 0.5)
                .toggleWhenActive(new IntakeCommand(intake));

        new Trigger(() -> driver.getTrigger(GamepadKeys.Trigger.RIGHT_TRIGGER) > 0.5)
                .toggleWhenActive(new ShootCommand(
                        shooter,
                        drivetrain,
                        intake,
                        () -> target,
                        () -> Tracking.getSide(alliance, drivetrain.getPosition())
                ));

        operator.getGamepadButton(GamepadKeys.Button.A)
                .toggleWhenPressed(new OuttakeCommand(
                        intake
                ));

        new Trigger(() -> operator.getTrigger(GamepadKeys.Trigger.LEFT_TRIGGER) > 0.5)
                .toggleWhenActive(new ResetHeadingCommand(drivetrain));

        new Trigger(() -> operator.getTrigger(GamepadKeys.Trigger.RIGHT_TRIGGER) > 0.5)
                .toggleWhenActive(new ResetPoseCommand(drivetrain, alliance));

//        driver.getGamepadButton(GamepadKeys.Button.A)
//                .toggleWhenPressed(new RampCommand(hardwareMap));
    }

    public void configureGamepads(){
        driver = new GamepadEx(gamepad1);
        operator = new GamepadEx(gamepad2);
    }

    private void configureTelemetry() {
        telemetry.addData("Target", () -> target);
        telemetry.addData("Position", drivetrain::getPosition);
        telemetry.addData("RPM", shooter::getRPM);
        telemetry.addData("Hood Position", shooter::getHoodAngle);
        telemetry.addData("Distance", () -> drivetrain.getPosition().distance(target));
    }

}
