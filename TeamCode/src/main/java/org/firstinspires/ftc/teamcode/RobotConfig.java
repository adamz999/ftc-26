package org.firstinspires.ftc.teamcode;


import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.PIDCoefficients;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.seattlesolvers.solverslib.util.InterpLUT;

public class RobotConfig {

    public static Pose lastPose = null;

    // seperate file

    public enum Alliance {
        RED,
        BLUE
    }

    public static class Shooter {
        public static final double FLYWHEEL_RADIUS_INCHES = 1;
        public static final double MIN_ANGLE = 10;
        public static final double MAX_ANGLE = 60;

        public static final double TPR = 28;
        public static final double MAX_RPM = 6000;

        public static final PIDFCoefficients shooterCoefficients = new PIDFCoefficients(0.0005, 0.0, 0.0, 0.00017);
        public static final PIDCoefficients turretCoefficients = new PIDCoefficients(0.002, 0, 0.001);

        // 6 samples for each table
        public static final InterpLUT shootPowerTable = new InterpLUT()
                .add(26.0387262410975, 3000)
                .add(37.205646772948164, 3000)
                .add(44.25170213766632,  3300)
                .add(66.23001717885658, 3850)
                .createLUT();

        public static final InterpLUT hoodAngleTable = new InterpLUT()
                .add(26.0387262410975, .2)
                .add(37.205646772948164, 0.3)
                .add(44.25170213766632, 0.45)
                .add(66.23001717885658, 0.45)
                .createLUT();


    }

    public static class Hardware {
        public static final String FRONT_LEFT = "fl";
        public static final String BACK_LEFT = "bl";
        public static final String FRONT_RIGHT = "fr";
        public static final String BACK_RIGHT = "br";

        public static final String TURRET = "turretMotor";
        public static final String SHOOTER_1 = "shooter1";
        public static final String SHOOTER_2 = "shooter2";
        public static final String SHOOTER_HOOD = "shooterHood";
        public static final String INTAKE = "intake";
        public static final String INTAKE2 = "intake2";
        public static final String RAMP = "rampServo";

    }

    public static class Field {
        public static final Pose RED_HIVE_1 = new Pose(57.31, 54.32);
        public static final Pose RED_HIVE_2 = new Pose(57.31, 87.03);
        public static final Pose BLUE_HIVE_1 = new Pose(84.04, 49.83);
        public static final Pose BLUE_HIVE_2 = new Pose(84.04, 87.03);
    }


}
