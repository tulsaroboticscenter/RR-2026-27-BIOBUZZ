package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;

public class RedPoses {
    public static final PoseFactory poseFactory = PoseFactory.degrees().mirrorX(70.5);

    public static final Pose hiveStartFront = poseFactory.of(56, 8, 270);
    public static final Pose hiveStartSide = poseFactory.of(9, 23, 0);
    public static final Pose hiveShootPose = poseFactory.of(56, 20, 270);
    public static final Pose blueStart = poseFactory.of(82, 135, 90);
    public static final Pose blueHive = poseFactory.of(82, 109, 90);
    public static final Pose point2 = poseFactory.of(22.7501, 35.5613, -179.2889);
    public static final Pose point3 = poseFactory.of(17, 104, 100.7807);
    public static final Pose parkingControlPoint = poseFactory.of(79,123, 0);
    public static final Pose loadingZoneFar = poseFactory.of(15, 123, 0);
    public static final Pose loadingZoneNear = poseFactory.of(15, 90, 0);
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
