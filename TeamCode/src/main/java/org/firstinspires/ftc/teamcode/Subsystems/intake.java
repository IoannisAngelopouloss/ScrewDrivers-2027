package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class intake {

    // ---------- Settings ----------
    private static final String MOTOR_NAME = "intake";              // name in the Robot Configuration
    private static final DcMotorSimple.Direction DIRECTION =
            DcMotorSimple.Direction.FORWARD;                        // flip to REVERSE if it spins the wrong way
    private static final double POWER = 1.0;                        // 0..1

    private final DcMotor motor;
    private boolean on = false;

    public intake(HardwareMap hardwareMap) {
        motor = hardwareMap.get(DcMotor.class, MOTOR_NAME);
        motor.setDirection(DIRECTION);
        motor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
    }

    public void toggle() {
        on = !on;
    }

    public void update() {
        motor.setPower(on ? POWER : 0.0);
    }

    public void stop() {
        on = false;
        motor.setPower(0.0);
    }

    public boolean isOn() {
        return on;
    }
}