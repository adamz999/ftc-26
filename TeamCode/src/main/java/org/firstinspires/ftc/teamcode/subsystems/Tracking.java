package org.firstinspires.ftc.teamcode.subsystems;

import com.pedropathing.math.Pose;

import org.firstinspires.ftc.teamcode.RobotConfig;

public final class Tracking {

    private Tracking() {}

    public enum Side {
        LEFT,
        RIGHT
    }

    public static Side getSide(RobotConfig.Alliance alliance, Pose position) {

        boolean red = alliance == RobotConfig.Alliance.RED;

        Pose hive1 = red
                ? RobotConfig.Field.RED_HIVE_1
                : RobotConfig.Field.BLUE_HIVE_1;

        Pose hive2 = red
                ? RobotConfig.Field.RED_HIVE_2
                : RobotConfig.Field.BLUE_HIVE_2;

        return position.distance(hive1) < position.distance(hive2)
                ? Side.LEFT
                : Side.RIGHT;
    }

    public static Pose getTarget(RobotConfig.Alliance alliance, Pose position) {

        boolean red = alliance == RobotConfig.Alliance.RED;

        Pose hive1 = red
                ? RobotConfig.Field.RED_HIVE_1
                : RobotConfig.Field.BLUE_HIVE_1;

        Pose hive2 = red
                ? RobotConfig.Field.RED_HIVE_2
                : RobotConfig.Field.BLUE_HIVE_2;

        return position.distance(hive1) < position.distance(hive2)
                ? hive1
                : hive2;
    }
}