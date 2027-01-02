package org.firstinspires.ftc.teamcode.commands.driver;

import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.util.Range;
import com.seattlesolvers.solverslib.command.CommandBase;
import com.seattlesolvers.solverslib.controller.PDController;

import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;

import java.util.function.Supplier;

public class DriveCommand extends CommandBase {

    private static final double HEADING_TOLERANCE = Math.toRadians(.5);

    private final PDController headingController = new PDController(0.85, 0.05);

    private final Drivetrain drivetrain;
    private final Supplier<Boolean> shootingSupplier;
    private final Supplier<DrivePowers> drivePowersSupplier;
    private final Supplier<Pose> targetSupplier;

    public DriveCommand(
            Drivetrain drivetrain,
            Supplier<DrivePowers> drivePowersSupplier,
            Supplier<Pose> targetSupplier,
            Supplier<Boolean> shootingSupplier
    ) {
        this.drivetrain = drivetrain;
        this.drivePowersSupplier = drivePowersSupplier;
        this.targetSupplier = targetSupplier;
        this.shootingSupplier = shootingSupplier;

        addRequirements(drivetrain);
    }

    @Override
    public void execute() {

        DrivePowers currentPowers = drivePowersSupplier.get();

        double forward = currentPowers.forward();
        double strafe = currentPowers.strafe();
        double rot = currentPowers.turn();

        if (shootingSupplier.get()) {

            Pose pose = drivetrain.getPosition();
            Pose target = targetSupplier.get();

            double deltaX = target.x() - pose.x();
            double deltaY = target.y() - pose.y();

            double targetHeading = Math.atan2(deltaY, deltaX);

            double error = targetHeading - pose.heading();

            error = Math.atan2(
                    Math.sin(error),
                    Math.cos(error)
            );

            if (Math.abs(error) > HEADING_TOLERANCE) {

                rot = Range.clip(
                        headingController.calculate(0, error),
                        -1.0,
                        1.0
                );

            } else {

                rot = 0;
            }

        } else {

            rot = currentPowers.turn();
        }

        drivetrain.drive(new DrivePowers(
                forward,
                strafe,
                rot
        ));
    }

    @Override
    public boolean isFinished() {
        return false;
    }

    @Override
    public void end(boolean interrupted) {
        drivetrain.setAimed(false);
        drivetrain.stop();
    }
}