//package org.firstinspires.ftc.teamcode.opmodes;
//
//import com.pedropathing.follower.ManualDrive;
//import com.pedropathing.math.Pose;
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//import com.seattlesolvers.solverslib.command.CommandScheduler;
//import com.seattlesolvers.solverslib.command.button.Trigger;
//import com.seattlesolvers.solverslib.gamepad.GamepadEx;
//import com.seattlesolvers.solverslib.gamepad.GamepadKeys;
//
//import org.firstinspires.ftc.teamcode.RobotConfig;
//import org.firstinspires.ftc.teamcode.base.Robot;
//import org.firstinspires.ftc.teamcode.commands.driver.DriveCommand;
//import org.firstinspires.ftc.teamcode.commands.driver.IntakeCommand;
//import org.firstinspires.ftc.teamcode.commands.driver.ShootCommand;
//import org.firstinspires.ftc.teamcode.subsystems.Tracking;
//
//@TeleOp(name = "Blue Tele Op")
//public class BlueTeleOpCMD extends Robot {
//
//    private GamepadEx driver, operator;
//    private final RobotConfig.Alliance alliance = RobotConfig.Alliance.BLUE;
//
//    @Override
//    public void initialize() {
//        initSubsystems(
//                RobotConfig.lastPose != null ? RobotConfig.lastPose : new Pose(141.5,141.5,Math.toRadians(180))
//        );
//
//        configureGamepads();
//        configureBindings();
//        configureDefaultCommands();
//        configureTelemetry();
//
//    }
//
//    Pose target = Pose.zero();
//
//    @Override
//    public void periodic(){
//        drivetrain.periodic();
//        target = Tracking.getTarget(alliance, drivetrain.getPosition());
//        telemetry.update();
//    }
//
//    public void configureDefaultCommands(){
//        CommandScheduler.getInstance().setDefaultCommand(
//                drivetrain,
//                new DriveCommand(
//                        drivetrain,
//                        () -> ManualDrive.fieldCentric(
//                                -driver.getLeftY(),
//                                -driver.getLeftX(),
//                                -driver.getRightX(),
//                                -drivetrain.getPosition().heading(),
//                                RobotConfig.Drivetrain.BLUE_HEADING_OFFSET
//                        ),
//                        () -> target,
//                        () -> shooter.isShooting()
//                )
//        );
//    }
//
//    public void configureBindings(){
//        new Trigger(() -> driver.getTrigger(GamepadKeys.Trigger.LEFT_TRIGGER) > 0.5)
//                .toggleWhenActive(new IntakeCommand(intake));
//
//        new Trigger(() -> driver.getTrigger(GamepadKeys.Trigger.RIGHT_TRIGGER) > 0.5)
//                .toggleWhenActive(new ShootCommand(
//                        shooter,
//                        drivetrain,
//                        intake,
//                        () -> target
//                ));
//    }
//
//    public void configureGamepads(){
//        driver = new GamepadEx(gamepad1);
//        operator = new GamepadEx(gamepad2);
//    }
//
//    private void configureTelemetry() {
//        telemetry.addData("Target", () -> target);
//        telemetry.addData("Position", drivetrain::getPosition);
////        telemetry.addData("RPM", shooter::getRPM);
////        telemetry.addData("Hood Position", shooter::getHoodAngle);
//        telemetry.addData("Distance", () -> drivetrain.getPosition().distance(target));
//        telemetry.addData("Aimed", drivetrain::isAimed);
//        telemetry.addData("Shooter Ready", shooter::isReady);
//
//    }
//
//}
