package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

/**
 *
 */
public class servo {

    private static final String SERVO_1_NAME = "servo1";
    private static final String SERVO_2_NAME = "servo2";


    private static final boolean SERVO_1_REVERSED = false;
    private static final boolean SERVO_2_REVERSED = false;

    private static final double POSITION_OFF = 0.0;
    private static final double POSITION_ON = 1.0;

    private final Servo servo1;
    private final Servo servo2;
    private boolean on = false;

    public servo(HardwareMap hardwareMap) {
        servo1 = hardwareMap.get(Servo.class, SERVO_1_NAME);
        servo2 = hardwareMap.get(Servo.class, SERVO_2_NAME);

        servo1.setDirection(SERVO_1_REVERSED ? Servo.Direction.REVERSE : Servo.Direction.FORWARD);
        servo2.setDirection(SERVO_2_REVERSED ? Servo.Direction.REVERSE : Servo.Direction.FORWARD);

        servo1.setPosition(POSITION_OFF);
        servo2.setPosition(POSITION_OFF);
    }

    public void toggle() {
        on = !on;
    }

    public void update() {
        double position = on ? POSITION_ON : POSITION_OFF;
        servo1.setPosition(position);
        servo2.setPosition(position);
    }

    public boolean isOn() {
        return on;
    }
}