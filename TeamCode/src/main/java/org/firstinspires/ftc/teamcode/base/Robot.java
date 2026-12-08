package org.firstinspires.ftc.teamcode.base;

import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import java.util.ArrayList;
import java.util.List;

public abstract class Robot extends LinearOpMode {

    protected Drivetrain drivetrain;

    public static HardwareMap HARDWARE_MAP;

    private final ElapsedTime runtime = new ElapsedTime();
    public final List<Subsystem> subsystems = new ArrayList<>();
    public boolean autoPeriodic = false;
    public boolean autoInit = true;
    public boolean autoStop = true;

    public abstract void initialize();

    public void periodic() {}

    public void onStop() {}
    public void onStart() {}

    @Override
    public final void runOpMode() {
        HARDWARE_MAP = this.hardwareMap;
        initialize();

        if(autoInit){
            for (Subsystem sub : subsystems) {
                if (sub != null) {
                    sub.init();
                }
            }
        }

        runtime.reset();
        waitForStart();
        onStart();

        while (opModeIsActive()) {
            if(autoPeriodic){
                for (Subsystem sub: subsystems){
                    if (sub != null) {
                        sub.periodic();
                    }
                }
            }
            periodic();
        }

        onStop();

        if(autoStop){
            for (Subsystem sub : subsystems) {
                if (sub != null) {
                    sub.stop();
                }
            }
        }

    }

    public double getElapsedTime(){
        return runtime.seconds();
    }

    protected void initSubsystems(Pose initialPose){
        autoPeriodic = true;
        drivetrain = new Drivetrain(initialPose);
        subsystems.add(drivetrain);
    }

}