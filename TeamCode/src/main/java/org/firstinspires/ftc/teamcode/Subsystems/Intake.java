package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Intake {
    private DcMotor motor;
    public Intake(HardwareMap hardwareMap) {
        this.motor = hardwareMap.get(DcMotor.class, "MOTORNAME");
    }
    public void update(Gamepad gamepad) {
        double inValue = gamepad.right_trigger;
        double outValue = gamepad.left_trigger;
        this.motor.setPower(inValue-outValue);
    }

}
