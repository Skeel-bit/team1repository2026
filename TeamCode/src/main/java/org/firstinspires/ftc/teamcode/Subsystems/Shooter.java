package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Shooter {
    private DcMotor motor;

    public Shooter(HardwareMap hardwareMap) {
        this.motor = hardwareMap.get(DcMotorEx.class, "shooter"); // adjust the name accordingly
        this.motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

//    public double encoderSpeedCalculation() {
//        double speed = (encodervalue2 - encodervalue1) / timeinterval;
//    }

    public void setMotorPower(double power) {
        this.motor.setPower(power);
    }
    public void update(Gamepad gamepad) {
        double trigger = gamepad.right_trigger;
        setMotorPower(trigger);
    }
}