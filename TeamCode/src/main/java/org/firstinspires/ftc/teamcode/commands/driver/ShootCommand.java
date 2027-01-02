package org.firstinspires.ftc.teamcode.commands.driver;
import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.math.Pose;
import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.RobotConfig;
import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;
import org.firstinspires.ftc.teamcode.subsystems.Tracking;

import java.util.function.Supplier;


public class ShootCommand extends CommandBase {

    private final Shooter shooter;
    private final Drivetrain drivetrain;
    private final Intake intake;
    private final Supplier<Pose> targetSupplier;
    private final Supplier<Tracking.Side> sideSupplier;

    public ShootCommand(Shooter shooter, Drivetrain drivetrain, Intake intake, Supplier<Pose> targetSupplier, Supplier<Tracking.Side> sideSupplier) {
        this.shooter = shooter;
        this.drivetrain = drivetrain;
        this.intake = intake;
        this.targetSupplier = targetSupplier;
        this.sideSupplier = sideSupplier;

        addRequirements(shooter);
    }

    @Override
    public void initialize() {
    }

    @Override
    public void execute(){

        updateShotParameters();

        if(shooter.isReady()){
            intake.feedToShooter();
            intake.run();
        }
        else{
            intake.stop();
        }

    }

    @Override
    public boolean isFinished() {
        return false;
    }


    @Override
    public void end(boolean interrupted) {
        shooter.stop();
        intake.stop();
    }

    private void updateShotParameters() {
        double distance = drivetrain.getPosition().distance(targetSupplier.get());
        if(sideSupplier.get() == Tracking.Side.LEFT){
            shooter.setRPM(RobotConfig.Shooter.leftShootTable.get(distance));
            shooter.setHoodAngle(RobotConfig.Shooter.leftHoodTable.get(distance));
        }
        else{
            shooter.setRPM(RobotConfig.Shooter.rightShootTable.get(distance));
            shooter.setHoodAngle(RobotConfig.Shooter.rightHoodTable.get(distance));
        }



    }
}
