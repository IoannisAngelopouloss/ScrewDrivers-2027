package org.firstinspires.ftc.teamcode.TeleOp;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Subsystems.drivetrain;
import org.firstinspires.ftc.teamcode.Subsystems.intake;
import org.firstinspires.ftc.teamcode.Subsystems.servo;
import org.firstinspires.ftc.teamcode.Subsystems.shooter;

@TeleOp()
public class TankDrive2 extends LinearOpMode {

    @Override
    public void runOpMode() {
        drivetrain drivetrain = new drivetrain(hardwareMap);
        intake intake = new intake(hardwareMap);
        shooter shooter = new shooter(hardwareMap);
        servo servo = new servo(hardwareMap);

        boolean lastA = false;
        boolean lastB = false;
        boolean lastY = false;

        waitForStart();

        while (opModeIsActive()) {

            double speed = gamepad1.right_trigger > 0.1 ? 1.0 : 0.5;
            drivetrain.drive(-gamepad1.left_stick_y, -gamepad1.right_stick_x, speed);

            if (gamepad1.a && !lastA) intake.toggle();
            lastA = gamepad1.a;
            intake.update();

            if (gamepad1.b && !lastB) shooter.toggle();
            lastB = gamepad1.b;
            shooter.update();

            if (gamepad1.y && !lastY) servo.toggle();
            lastY = gamepad1.y;
            servo.update();

            telemetry.addData("Left Power", drivetrain.getLeftPower());
            telemetry.addData("Right Power", drivetrain.getRightPower());
            telemetry.addData("Intake (A)", intake.isOn() ? "ON" : "OFF");
            telemetry.addData("Shooter (B)", shooter.isOn() ? "ON" : "OFF");
            telemetry.addData("Servo (Y)", servo.isOn() ? "1" : "0");
            telemetry.update();
        }

        intake.stop();
        shooter.stop();
    }
}