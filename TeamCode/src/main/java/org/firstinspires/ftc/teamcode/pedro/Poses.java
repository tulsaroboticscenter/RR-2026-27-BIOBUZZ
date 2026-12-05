package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;

public class Poses {
    public static final PoseFactory poseFactory = PoseFactory.degrees();

    public static double flywheelSpeed = 1100;

    public static final Pose startOppositeSide = poseFactory.of(58.4966, 135.5452, 90);
    public static final Pose redHiveOppositeShootPosition = poseFactory.of(58.585, 119.1895, 90);
    public static final Pose redHiveFarParkCornerStart = poseFactory.of(58.585, 119.1895, 90);
    public static final Pose redHiveFarParkCorner = poseFactory.of(12.7077, 118.7883, 0);
    public static final Pose start = poseFactory.of(58.8866, 7.1839, 90);
    public static final Pose redHiveShootingSpot = poseFactory.of(59.1237, 29.5269, -90.6081);
    public static final Pose loadingZoneFarSide = poseFactory.of(12.0751, 121.8813, 21.0199);
    public static final Pose loadingZoneFarSideControl1 = poseFactory.of(63.1305, 141.5, 0);
    public static final Pose loadingZoneNearSide = poseFactory.of(10.1936, 89.1968, -92.1067);
    public static final Pose loadingZoneNearSideControl1 = poseFactory.of(7.9687, 28.7131, 0);
    public static final Pose hiveStartFront = poseFactory.of(56, 8, 270);
    public static final Pose hiveStartSide = poseFactory.of(9, 23, 0);
    public static final Pose hiveShootPose = poseFactory.of(56, 10, 270);
    public static final Pose hiveShootPoseRotated = poseFactory.of(56, 20, 90);
    public static final Pose hiveOppositeSide = poseFactory.of(56, 105, 270);
    public static final Pose blueStart = poseFactory.of(82, 135, 90);
    public static final Pose blueHive = poseFactory.of(82, 109, 90);
    public static final Pose point2 = poseFactory.of(22.7501, 35.5613, -179.2889);
    public static final Pose point3 = poseFactory.of(17, 104, 100.7807);
    public static final Pose parkingControlPoint = poseFactory.of(79,123, 0);
    public static final Pose loadingZoneFar = poseFactory.of(10, 115, 0);
    public static final Pose loadingZoneNearEdge = poseFactory.of(10, 85, 0);
    public static final Pose loadingZoneNear = poseFactory.of(13, 83, 0);
    public static final Pose redLoadingZoneCorner = poseFactory.of(10, 118, 0);
    public static final Pose redLoadingZoneField = poseFactory.of(10, 95, 0);
    public static final Pose redGardenCorner = poseFactory.of(23, 22, 0);
    public static final Pose redOtherCorner = poseFactory.of(23, 118, 0);
    public static final Pose blueGardenCorner = poseFactory.of(118, 119, 0);
    public static final Pose blueOtherCorner = poseFactory.of(118, 22, 0);
    public static final Pose center = poseFactory.of(70.5, 70.5, 0);
    public static final Pose middleRedLoadingZoneSide = poseFactory.of(70.5, 119, 0);
    public static final Pose middleBlueLoadingZoneSide = poseFactory.of(70.5, 22, 0);
    public static final Pose redSideCenter = poseFactory.of(22, 70.5, 0);
    public static final Pose blueSideCenter = poseFactory.of(118, 70.5, 0);
    public static final Pose timeOutCorner = poseFactory.of(0, 0, 0);
}
