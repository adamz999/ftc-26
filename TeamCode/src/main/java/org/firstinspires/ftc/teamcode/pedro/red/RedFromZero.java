package org.firstinspires.ftc.teamcode.pedro.red;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class RedFromZero {

    private static final PoseFactory poseFactory = PoseFactory.degrees();

    public static final Pose start = poseFactory.of(0, 0, 0);
    private static final Pose path1 = poseFactory.of(83.8982, 21.8679, 90);
    private static final Pose path1Control1 = poseFactory.of(43.6, 21.3266, 0);

    private static final Pose point2Start = poseFactory.of(83.8982, 21.8679, 90);
    private static final Pose point2 = poseFactory.of(130.693, 129.8004, 90);
    private static final Pose point2Control1 = poseFactory.of(138.5131, 48.4226, 0);
    private static final Pose point2Control2 = poseFactory.of(95.9037, 91.1506, 0);

    private static final Pose point3Start = poseFactory.of(130.693, 129.8004, 90);
    private static final Pose point3 = poseFactory.of(85.1466, 109.9013, 270);
    private static final Pose point3Control1 = poseFactory.of(97.0608, 129.7112, 0);

    private static final Pose point4Start = poseFactory.of(85.1466, 109.9013, 270);
    private static final Pose point4 = poseFactory.of(129.4017, 40.0342, 270);
    private static final Pose point4Control1 = poseFactory.of(123.0924, 112.7807, 0);

    public static Path path1() {
        return Paths.curve(start, path1Control1, path1).linear(start, path1);
    }

    public static Path path2() {
        return Paths.curve(point2Start, point2Control1, point2Control2, point2)
                .linear(point2Start, point2);
    }

    public static Path path3() {
        return Paths.curve(point3Start, point3Control1, point3)
                .linear(point3Start, point3);
    }

    public static Path path4() {
        return Paths.curve(point4Start, point4Control1, point4)
                .linear(point4Start, point4);
    }
}