//package org.firstinspires.ftc.teamcode.opmodes;
//
//import com.pedropathing.follower.ManualDrive;
//import com.pedropathing.math.Pose;
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//import com.seattlesolvers.solverslib.command.CommandScheduler;
//import com.seattlesolvers.solverslib.gamepad.GamepadEx;
//import com.seattlesolvers.solverslib.gamepad.GamepadKeys;
//import org.firstinspires.ftc.teamcode.RobotConfig;
//import org.firstinspires.ftc.teamcode.base.Robot;
//import org.firstinspires.ftc.teamcode.commands.DriveCommand;
//import org.firstinspires.ftc.teamcode.commands.ShootCommand;
//import org.firstinspires.ftc.teamcode.commands.TurretCommand;
//
//@TeleOp(name = "Red Tele Op")
//public class RedTeleOpCMD extends Robot {
//
//    private GamepadEx driver, operator;
//    private final RobotConfig.Alliance alliance = RobotConfig.Alliance.RED;
//
//    @Override
//    public void initialize() {
//        initSubsystems(
//                RobotConfig.lastPose != null ? RobotConfig.lastPose : new Pose(0,0,0)
//        );
//
//        configureGamepads();
//        configureBindings();
//        configureDefaultCommands();
//
//    }
//
//    Pose target = Pose.zero();
//
//    @Override
//    public void periodic(){
//        drivetrain.periodic();
//
//        target = turret.getTarget(drivetrain.getPosition(), alliance);
//
//        turret.periodic();
//
//    }
//
//    public void configureDefaultCommands(){
//        CommandScheduler.getInstance().setDefaultCommand(
//                drivetrain,
//                new DriveCommand(
//                        drivetrain,
//                        () -> ManualDrive.fieldCentric(
//                                -driver.getLeftY(),
//                                driver.getLeftX(),
//                                driver.getRightX(),
//                                drivetrain.getPosition().heading()
//                        )
//                )
//        );
//
//        CommandScheduler.getInstance().setDefaultCommand(
//                turret,
//                new TurretCommand(
//                        turret,
//                        drivetrain,
//                        shooter,
//                        () -> target
//                )
//        );
//    }
//
//    public void configureBindings(){
//        driver.getGamepadButton(GamepadKeys.Button.A)
//                .toggleWhenPressed(new ShootCommand(
//                        shooter,
//                        drivetrain,
//                        () -> target
//                )
//        );
//    }
//
//    public void configureGamepads(){
//        driver = new GamepadEx(gamepad1);
//        operator = new GamepadEx(gamepad2);
//    }
//
//}
