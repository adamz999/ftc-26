package org.firstinspires.ftc.teamcode.base;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.Subsystem;

public abstract class SubsystemBase implements Subsystem {
    protected HardwareMap hardwareMap = Robot.HARDWARE_MAP;
    protected boolean enabled = true;

    public abstract void init();

    public void periodic() {}

    public void stop() {}

    public void disable() {
        enabled = false;
    }

    public void setHardwareMap(HardwareMap map){
        hardwareMap = map;
    }

}
