//package org.firstinspires.ftc.teamcode.commands;
//
//import com.pedropathing.math.Pose;
//import com.pedropathing.math.Velocity;
//import com.seattlesolvers.solverslib.command.CommandBase;
//
//import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
//import org.firstinspires.ftc.teamcode.subsystems.Shooter;
//import org.firstinspires.ftc.teamcode.subsystems.Turret;
//
//import java.util.function.Supplier;
//
//public class TurretCommand extends CommandBase {
//
//    private final Turret turret;
//    private final Drivetrain drivetrain;
//    private final Shooter shooter;
//    private final Supplier<Pose> targetSupplier;
//
//    public TurretCommand(Turret turret, Drivetrain drivetrain, Shooter shooter, Supplier<Pose> targetSupplier){
//        this.turret = turret;
//        this.drivetrain = drivetrain;
//        this.shooter = shooter;
//        this.targetSupplier = targetSupplier;
//        addRequirements(turret);
//    }
//
//    @Override
//    public void initialize() {
//        updateTrackParameters();
//    }
//
//    @Override
//    public void execute(){
//        updateTrackParameters();
//    }
//
//    @Override
//    public boolean isFinished() {
//        return false;
//    }
//
//
//    @Override
//    public void end(boolean interrupted) {
//    }
//
//    public void updateTrackParameters(){
//        Velocity velocity = drivetrain.getVelocity();
//        Pose position = drivetrain.getPosition();
//        turret.turn(position, targetSupplier.get(), velocity, shooter.getRPM(), shooter.getHoodAngle());
//    }
//
//}
