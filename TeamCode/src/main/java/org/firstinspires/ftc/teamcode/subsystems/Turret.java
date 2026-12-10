package org.firstinspires.ftc.teamcode.subsystems;

import com.pedropathing.math.Pose;
import com.pedropathing.math.Velocity;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.Range;
import com.seattlesolvers.solverslib.controller.PDController;

import org.firstinspires.ftc.teamcode.RobotConfig;
import org.firstinspires.ftc.teamcode.base.Kinematics;
import org.firstinspires.ftc.teamcode.base.SubsystemBase;

public class Turret extends SubsystemBase {

    private DcMotor turretMotor;

    @Override
    public void init() {
        turretMotor = hardwareMap.get(DcMotor.class, RobotConfig.Hardware.TURRET);
    }

    double targetAngle = 0;
    double currentAngle = 0;

    private final PDController controller = new PDController(
            RobotConfig.Shooter.turretCoefficients.p,
            RobotConfig.Shooter.turretCoefficients.d
    );

    // remove these after, for testing
    public void turn(Pose position, Pose target, Velocity velocity, double RPM, double theta) {
        double t = Kinematics.ShooterFlightTime(position.distance(target), RPM, theta);

        double leadX = position.x() - velocity.vx * t;
        double leadY = position.y() - velocity.vy * t;
        double leadHeading = position.heading() - velocity.omega * t;

        targetAngle = Math.atan2(target.y() - leadY, target.x() - leadX) - leadHeading;
    }

    public Pose getTarget(Pose position, RobotConfig.Alliance alliance){

        if(alliance == RobotConfig.Alliance.RED){
            if (position.distance(RobotConfig.Field.RED_HIVE_1) > position.distance(RobotConfig.Field.RED_HIVE_2)){
                return RobotConfig.Field.RED_HIVE_1;
            }
            else{
                return RobotConfig.Field.RED_HIVE_2;
            }
        }
        else if(alliance == RobotConfig.Alliance.BLUE){
            if (position.distance(RobotConfig.Field.BLUE_HIVE_1) > position.distance(RobotConfig.Field.BLUE_HIVE_2)){
                return RobotConfig.Field.BLUE_HIVE_1;
            }
            else{
                return RobotConfig.Field.BLUE_HIVE_2;
            }
        }

        return Pose.zero();

    }

    @Override
    public void periodic() {
        currentAngle = getAngle();

        double error = Math.atan2(
                Math.sin(targetAngle - currentAngle),
                Math.cos(targetAngle - currentAngle)
        );

        turretMotor.setPower(Range.clip(controller.calculate(0, -error), -1, 1));
    }

    public double getAngle() {
        return turretMotor.getCurrentPosition() * (2 * Math.PI / RobotConfig.Shooter.TPR);
    }

    public double getAngleDegrees() {
        return Math.toDegrees(getAngle());
    }



}
