package org.firstinspires.ftc.teamcode.pathingauto;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow; //🥖
import static org.firstinspires.ftc.teamcode.pedro.Poses.flywheelSpeed;
import static org.firstinspires.ftc.teamcode.pedro.Poses.hiveFarParkCorner;
import static org.firstinspires.ftc.teamcode.pedro.Poses.hiveFarParkCornerStart;
import static org.firstinspires.ftc.teamcode.pedro.Poses.hiveOppositeShootPosition;
import static org.firstinspires.ftc.teamcode.pedro.Poses.hiveStartSide;
import static org.firstinspires.ftc.teamcode.pedro.Poses.startOppositeSide;

import com.pedropathing.api.Paths;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.paths.Path;
import com.pedropathing.utils.Timer;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.pedro.Constants;

//🥖

@Autonomous(name = "Wait Shoot on the Opposite Side and Park Far", group = "Pedro - Waiting")
public class WaitShootOppositeParkFar extends LinearOpMode {
    private Follower follower;
    Timer waitTimer = new Timer();
    double waitingSeconds = 14;

    //🥖
    DcMotorEx flywheel;
    //🥖
    DcMotorEx flywheel2;
    DcMotor intake;
    DcMotor intake2;
    Servo servoGate;
    //I am the jubilant one
    //however I have a challenge for you
    //find my 8 baguettes
    //and you shall win

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                follow(follower, hiveOppositeShootPosition()),
                shootPreload,
                follow(follower, hiveFarParkCorner())
                //🥖
        );
    }

    Timer flywheelTimer = new Timer();
    double shootingSeconds = 4;

    @Override
    public void runOpMode() {
        Scheduler.reset();

        flywheel = hardwareMap.get(DcMotorEx.class, "flywheel");
        flywheel2 = hardwareMap.get(DcMotorEx.class, "flywheel2");
        intake = hardwareMap.get(DcMotor.class, "intake");
        intake2 = hardwareMap.get(DcMotor.class, "intake2");
        servoGate = hardwareMap.get(Servo.class, "servoGate");

        flywheel.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        flywheel2.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        flywheel.setDirection(DcMotorEx.Direction.REVERSE); //me when the ; is forgotten
        flywheel2.setDirection(DcMotorEx.Direction.FORWARD); // idk A NINTH BAUGETTE?!
        intake2.setDirection(DcMotorEx.Direction.REVERSE);

        follower = Constants.create(hardwareMap);
        follower.setPose(hiveStartSide);
        follower.update();
        //🥖

        waitForStart();
        waitTimer.reset();
        servoGate.setPosition(0.6);
        schedule(autoRoutine());

        while (opModeIsActive()) {
            // Wait on the side wall until alliance partner shoots first, then shoot and park
            if (waitTimer.seconds() > waitingSeconds) {
                follower.update();
                Scheduler.execute();

                telemetry.addData("x", follower.pose().x());
                telemetry.addData("y", follower.pose().y());
                telemetry.addData("heading", follower.pose().heading());

                if (follower.currentPath() != null) {
                    telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
                    telemetry.addData("Path number", follower.pathIndex());
                }
                    //🥖
            }

            telemetry.update();
        }
    }
    public Path hiveOppositeShootPosition() {
        return Paths.line(startOppositeSide, hiveOppositeShootPosition).linear(startOppositeSide, hiveOppositeShootPosition);
    }

    public Path hiveFarParkCorner() {
        return Paths.line(hiveFarParkCornerStart, hiveFarParkCorner).linear(hiveFarParkCornerStart, hiveFarParkCorner);
    }
    public Command shootPreload = Command.build()
            .setStart(() -> {
                flywheelTimer.reset();
            })
            .setExecute(() -> {
                flywheel.setVelocity(flywheelSpeed);
                flywheel2.setVelocity(flywheelSpeed);
                if (flywheelTimer.seconds() > 2) {
                    intake2.setPower(0.8);
                    intake.setPower(0.8);
                    //🥖
                }
            })
            .setDone(() -> flywheelTimer.seconds() > shootingSeconds)
            .setEnd(endCondition -> {
                flywheel.setVelocity(0);
                flywheel2.setVelocity(0);
                intake.setPower(0);
                intake2.setPower(0);})
            .requiring(flywheel, intake, intake2);
}
