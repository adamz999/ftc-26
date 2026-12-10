package org.firstinspires.ftc.teamcode.base;

import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.CommandScheduler;

import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;
import org.firstinspires.ftc.teamcode.subsystems.Turret;

import java.util.ArrayList;
import java.util.List;

public abstract class Robot extends LinearOpMode {

    protected Drivetrain drivetrain;
    protected Shooter shooter;
    protected Turret turret;

    protected boolean enableDrivetrain = true;
    protected boolean enableShooter = true;
    protected boolean enableTurret = true;

    public static HardwareMap HARDWARE_MAP;

    private final ElapsedTime runtime = new ElapsedTime();
    public final List<SubsystemBase> subsystems = new ArrayList<>();
//    public boolean autoPeriodic = false;
    public boolean autoInit = true;
    public boolean autoStop = true;

    public abstract void initialize();

    public void periodic() {}

    public void onStop() {}
    public void onStart() {}

    @Override
    public final void runOpMode() {

        Scheduler.reset();
        CommandScheduler.getInstance().reset();

        HARDWARE_MAP = this.hardwareMap;
        initialize();

        if(autoInit){
            for (SubsystemBase sub : subsystems) {
                if (sub != null) {
                    sub.init();
                }
            }
        }

        runtime.reset();
        waitForStart();
        onStart();

        while (opModeIsActive()) {
            CommandScheduler.getInstance().run();
//            if(autoPeriodic){
//                for (SubsystemBase sub: subsystems){
//                    if (sub != null) {
//                        sub.periodic();
//                    }
//                }
//            }
            periodic();
        }

        onStop();


        if(autoStop){
            for (SubsystemBase sub : subsystems) {
                if (sub != null) {
                    sub.stop();
                }
            }
        }

        Scheduler.reset();
        CommandScheduler.getInstance().reset();

    }

    public double getElapsedTime(){
        return runtime.seconds();
    }

    protected void initSubsystems(Pose initialPose){
        subsystems.clear();

        if (enableDrivetrain) {
            drivetrain = new Drivetrain(initialPose);
            subsystems.add(drivetrain);
        } else {
            drivetrain = null;
        }

        if (enableShooter) {
            shooter = new Shooter();
            subsystems.add(shooter);
        } else {
            shooter = null;
        }

        if (enableTurret) {
            turret = new Turret();
            subsystems.add(turret);
        } else {
            turret = null;
        }
    }

}