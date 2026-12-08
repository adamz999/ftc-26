package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class AutoPaths {

    // RED FULL AUTO
    // rename all these paths :(

    private static final PoseFactory poseFactory = PoseFactory.degrees();

    public static final Pose start = poseFactory.of(58.6169, 9.3085, 90);
    private static final Pose path1 = poseFactory.of(18.6156, 47.2153, 180);
    private static final Pose path1Control1 = poseFactory.of(36.6341, 51.4033, 0);
    private static final Pose point2Start = poseFactory.of(18.6156, 47.2153, 180);
    private static final Pose point2 = poseFactory.of(4.4861, 47.1413, 180);
    private static final Pose point3 = poseFactory.of(13.832, 47.16, -179.8852);
    private static final Pose point4Start = poseFactory.of(13.832, 47.16, 180);
    private static final Pose point4 = poseFactory.of(57.9468, 112.5774, 270);
    private static final Pose point4Control1 = poseFactory.of(19.2277, 106.2258, 0);
    private static final Pose point5Start = poseFactory.of(57.9468, 112.5774, 270);
    private static final Pose point5 = poseFactory.of(46.7991, 128.2564, 90);
    private static final Pose point6Start = poseFactory.of(46.7991, 128.2564, 90);
    private static final Pose point6 = poseFactory.of(46.6346, 133.6105, 90);
    private static final Pose point7 = poseFactory.of(46.6937, 124.7771, 90.3834);
    private static final Pose point8Start = poseFactory.of(46.6937, 124.7771, 90);
    private static final Pose point8 = poseFactory.of(58.1412, 112.2311, 270);
    private static final Pose point8Control1 = poseFactory.of(58.7827, 126.2737, 0);
    private static final Pose point9Start = poseFactory.of(58.1412, 112.2311, 270);
    private static final Pose point9 = poseFactory.of(8.6662, 108.4297, 270);

    // AFTER SHOOTING PATH
    public static Path leaveHive1() {
        return Paths.curve(start, path1Control1, path1).linear(start, path1);
    }

    // FLOWER INTAKE PATH
    public static Path intakeFlower1() {
        return Paths.line(point2Start, point2).linear(point2Start, point2);
    }

    // REVERSE FROM FLOWER
    public static Path reverseFlower1() {
        return Paths.line(point2, point3).reverseTangent();
    }

    // BEFORE SHOOT PATH
    public static Path driveHive2() {
        return Paths.curve(point4Start, point4Control1, point4).linear(point4Start, point4);
    }

    // AFTER SHOOT PATH
    public static Path leaveHive2() {
        return Paths.line(point5Start, point5).linear(point5Start, point5);
    }

    // FLOWER INTAKE PATH

    public static Path intakeFlower2() {
        return Paths.line(point6Start, point6).linear(point6Start, point6);
    }

    // REVERSE FROM FLOWER

    public static Path reverseFlower2() {
        return Paths.line(point6, point7).reverseTangent();
    }

    // BEFORE SHOOT PATH

    public static Path driveHive2Shoot() {
        return Paths.curve(point8Start, point8Control1, point8).linear(point8Start, point8);
    }

    // PARK PATH
    public static Path park() {
        return Paths.line(point9Start, point9).linear(point9Start, point9);
    }
}