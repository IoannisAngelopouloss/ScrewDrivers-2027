package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;

public class fieldDrive {

    // -------- Names in the Robot Configuration --------
    private static final String FRONT_LEFT_NAME  = "frontLeft";
    private static final String FRONT_RIGHT_NAME = "frontRight";
    private static final String BACK_LEFT_NAME   = "backLeft";
    private static final String BACK_RIGHT_NAME  = "backRight";
    private static final String IMU_NAME         = "imu";


    private static final DcMotorSimple.Direction FRONT_LEFT_DIRECTION  = DcMotorSimple.Direction.FORWARD;
    private static final DcMotorSimple.Direction BACK_LEFT_DIRECTION   = DcMotorSimple.Direction.FORWARD;
    private static final DcMotorSimple.Direction FRONT_RIGHT_DIRECTION = DcMotorSimple.Direction.REVERSE;
    private static final DcMotorSimple.Direction BACK_RIGHT_DIRECTION  = DcMotorSimple.Direction.REVERSE;


    private static final RevHubOrientationOnRobot.LogoFacingDirection LOGO_DIRECTION =
            RevHubOrientationOnRobot.LogoFacingDirection.UP;
    private static final RevHubOrientationOnRobot.UsbFacingDirection USB_DIRECTION =
            RevHubOrientationOnRobot.UsbFacingDirection.FORWARD;

    public static final boolean IMU_ORIENTATION_CONFIRMED = false;

    private static final boolean INVERT_STRAFE = false;
    private static final double STRAFE_CORRECTION = 1.1;

    private final DcMotor frontLeft, frontRight, backLeft, backRight;
    private final IMU imu;
    private double flPower, frPower, blPower, brPower;

    public fieldDrive(HardwareMap hardwareMap) {
        frontLeft  = hardwareMap.get(DcMotor.class, FRONT_LEFT_NAME);
        frontRight = hardwareMap.get(DcMotor.class, FRONT_RIGHT_NAME);
        backLeft   = hardwareMap.get(DcMotor.class, BACK_LEFT_NAME);
        backRight  = hardwareMap.get(DcMotor.class, BACK_RIGHT_NAME);

        frontLeft.setDirection(FRONT_LEFT_DIRECTION);
        frontRight.setDirection(FRONT_RIGHT_DIRECTION);
        backLeft.setDirection(BACK_LEFT_DIRECTION);
        backRight.setDirection(BACK_RIGHT_DIRECTION);

        for (DcMotor m : new DcMotor[]{frontLeft, frontRight, backLeft, backRight}) {
            m.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
            m.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        }

        imu = hardwareMap.get(IMU.class, IMU_NAME);
        imu.initialize(new IMU.Parameters(
                new RevHubOrientationOnRobot(LOGO_DIRECTION, USB_DIRECTION)));
        imu.resetYaw();
    }

    public void resetHeading() {
        imu.resetYaw();
    }
    public double getHeadingRad() {
        return imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.RADIANS);
    }

    public double getHeadingDeg() {
        return Math.toDegrees(getHeadingRad());
    }

    public YawPitchRollAngles getOrientation() {
        return imu.getRobotYawPitchRollAngles();
    }

    // ---------------- Driving ----------------
    public void drive(double forward, double strafe, double turn, double speed) {
        // Rotate the stick vector by -heading: field frame -> robot frame.
        double heading = getHeadingRad();
        double robotStrafe  = strafe * Math.cos(-heading) - forward * Math.sin(-heading);
        double robotForward = strafe * Math.sin(-heading) + forward * Math.cos(-heading);

        driveRobotCentric(robotForward, robotStrafe, turn, speed);
    }

    public void driveRobotCentric(double forward, double strafe, double turn, double speed) {
        if (INVERT_STRAFE) strafe = -strafe;
        strafe *= STRAFE_CORRECTION;

        double fl = forward + strafe + turn;
        double fr = forward - strafe - turn;
        double bl = forward - strafe + turn;
        double br = forward + strafe - turn;

        double max = Math.max(1.0,
                Math.max(Math.max(Math.abs(fl), Math.abs(fr)),
                        Math.max(Math.abs(bl), Math.abs(br))));

        setRawPowers(fl / max * speed, fr / max * speed, bl / max * speed, br / max * speed);
    }


    public void setRawPowers(double fl, double fr, double bl, double br) {
        flPower = fl; frPower = fr; blPower = bl; brPower = br;
        frontLeft.setPower(fl);
        frontRight.setPower(fr);
        backLeft.setPower(bl);
        backRight.setPower(br);
    }

    public void stop() {
        setRawPowers(0, 0, 0, 0);
    }

    public double getFrontLeftPower()  { return flPower; }
    public double getFrontRightPower() { return frPower; }
    public double getBackLeftPower()   { return blPower; }
    public double getBackRightPower()  { return brPower; }
}