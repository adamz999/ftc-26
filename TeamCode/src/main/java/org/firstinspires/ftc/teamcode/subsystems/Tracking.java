package org.firstinspires.ftc.teamcode.subsystems;

import com.pedropathing.math.Pose;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.RobotConfig;

public class Tracking {

    public static Pose GetTarget(RobotConfig.Alliance alliance, Pose position){

        if(alliance == RobotConfig.Alliance.RED){
            if(position.distance(RobotConfig.Field.RED_HIVE_1) < position.distance(RobotConfig.Field.RED_HIVE_2)){
                return RobotConfig.Field.RED_HIVE_1;
            }
            else{
                return RobotConfig.Field.RED_HIVE_2;
            }
        }

        else{
            if(position.distance(RobotConfig.Field.BLUE_HIVE_1) < position.distance(RobotConfig.Field.BLUE_HIVE_2)){
                return RobotConfig.Field.BLUE_HIVE_1;
            }
            else{
                return RobotConfig.Field.BLUE_HIVE_2;
            }
        }
    }

}
