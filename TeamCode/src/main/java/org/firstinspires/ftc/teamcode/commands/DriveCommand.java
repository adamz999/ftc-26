package org.firstinspires.ftc.teamcode.commands;

import com.pedropathing.drivetrain.DrivePowers;
import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.RobotConfig;
import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;

import java.util.function.DoubleSupplier;
import java.util.function.Supplier;

public class DriveCommand extends CommandBase {

    private final Drivetrain drivetrain;

    private final Supplier<DrivePowers> drivePowersSupplier;

    public DriveCommand(Drivetrain drivetrain, Supplier<DrivePowers> drivePowersSupplier){
        this.drivetrain = drivetrain;
        this.drivePowersSupplier = drivePowersSupplier;
        addRequirements(drivetrain);
    }

    @Override
    public void execute() {
        drivetrain.drive(
                drivePowersSupplier.get()
        );
    }

    @Override
    public boolean isFinished() {
        return false;
    }

    @Override
    public void end(boolean interrupted) {
        drivetrain.stop();
    }

}
