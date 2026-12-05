package org.firstinspires.ftc.teamcode.TeleOp;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Subsystems.fieldDrive;


@TeleOp
public class FieldCentricTeleOp extends LinearOpMode {

    private static final double NORMAL_SPEED = 1.0;
    private static final double SLOW_SPEED = 0.4;
    private static final double DEADZONE = 0.05;
    private static final double EXPONENT = 2.0;

    @Override
    public void runOpMode() {
        fieldDrive drive = new fieldDrive(hardwareMap);


        boolean slowMode = false;
        boolean lastA = false;
        boolean lastB = false;
        boolean lastY = false;

        if (!fieldDrive.IMU_ORIENTATION_CONFIRMED) {
            telemetry.addLine("WARNING: IMU orientation not confirmed in fieldDrive.java!");
        }
        telemetry.update();

        waitForStart();
        drive.resetHeading();

        while (opModeIsActive()) {

            // START + BACK: reset heading
            if (gamepad1.start && gamepad1.back) drive.resetHeading();

            if (gamepad1.right_bumper) slowMode = false;
            else if (gamepad1.left_bumper) slowMode = true;
            double speed = slowMode ? SLOW_SPEED : NORMAL_SPEED;

            double forward = shape(-gamepad1.left_stick_y);
            double strafe = shape(gamepad1.left_stick_x);
            double turn = shape(gamepad1.right_stick_x);

            drive.drive(forward, strafe, turn, speed);


            telemetry.addData("Mode", slowMode ? "SLOW" : "NORMAL");
            telemetry.addData("Heading (deg)", "%.1f", drive.getHeadingDeg());
            telemetry.addData("Input fwd/strafe/turn", "%.2f / %.2f / %.2f", forward, strafe, turn);
            telemetry.addData("FL / FR", "%.2f / %.2f", drive.getFrontLeftPower(), drive.getFrontRightPower());
            telemetry.addData("BL / BR", "%.2f / %.2f", drive.getBackLeftPower(), drive.getBackRightPower());

            if (!fieldDrive.IMU_ORIENTATION_CONFIRMED) {
                telemetry.addLine("WARNING: IMU orientation not confirmed!");
            }
            telemetry.update();
        }

        drive.stop();

    }
    private static double shape(double value) {
        double abs = Math.abs(value);
        if (abs < DEADZONE) return 0.0;
        double scaled = (abs - DEADZONE) / (1.0 - DEADZONE);
        return Math.copySign(Math.pow(scaled, EXPONENT), value);
    }
}