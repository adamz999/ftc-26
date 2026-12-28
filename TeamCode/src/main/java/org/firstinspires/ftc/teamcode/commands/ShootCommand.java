package org.firstinspires.ftc.teamcode.commands;

import com.pedropathing.math.Pose;
import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.RobotConfig;
import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;

import java.util.function.Supplier;

public class ShootCommand extends CommandBase {

    private final Shooter shooter;
    private final Drivetrain drivetrain;
    private final Supplier<Pose> targetSupplier;

    public ShootCommand(Shooter shooter, Drivetrain drivetrain, Supplier<Pose> targetSupplier) {
        this.shooter = shooter;
        this.drivetrain = drivetrain;
        this.targetSupplier = targetSupplier;

        addRequirements(shooter);
    }

    @Override
    public void initialize() {
    }

    @Override
    public void execute(){
        shooter.setRPM(3500);
    }

    @Override
    public boolean isFinished() {
        return false;
    }



    @Override
    public void end(boolean interrupted) {
        shooter.setRPM(0);
    }

    private void updateShotParameters() {
        double distance = drivetrain.getPosition().distance(targetSupplier.get());
//        shooter.setHoodAngle(RobotConfig.Shooter.hoodAngleTable.get(distance));
//        shooter.setRPM(RobotConfig.Shooter.shootPowerTable.get(distance));

    }
}
