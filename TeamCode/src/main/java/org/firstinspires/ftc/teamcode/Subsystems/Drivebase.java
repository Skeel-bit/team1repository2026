package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Drivebase {
    private DcMotor frontLeftMotor;
    private DcMotor frontRightMotor;
    private DcMotor backLeftMotor;
    private DcMotor backRightMotor;
    public Drivebase(HardwareMap hardwareMap) {
        this.frontLeftMotor = hardwareMap.get(DcMotor.class, "frontleft");
        this.frontRightMotor = hardwareMap.get(DcMotor.class, "frontright");
        this.backLeftMotor = hardwareMap.get(DcMotor.class, "backleft");
        this.backRightMotor = hardwareMap.get(DcMotor.class, "backright");

        this.frontRightMotor.setDirection(DcMotorSimple.Direction.REVERSE); // double check if these are correct motors
        this.backLeftMotor.setDirection(DcMotorSimple.Direction.REVERSE); // same here
    }

    public void controlWheelsUpdate(Gamepad gamepad1) {
        double y = -gamepad1.left_stick_y; // Remember, Y stick value is reversed
        double x = gamepad1.left_stick_x * 1.1; // Counteract imperfect strafing
        double rx = gamepad1.right_stick_x;

        // Denominator is the largest motor power (absolute value) or 1
        // This ensures all the powers maintain the same ratio,
        // but only if at least one is out of the range [-1, 1]
        double denominator = Math.max(Math.abs(y) + Math.abs(x) + Math.abs(rx), 1);
        double frontLeftPower = (y + x + rx) / denominator;
        double backLeftPower = (y - x + rx) / denominator;
        double frontRightPower = (y - x - rx) / denominator;
        double backRightPower = (y + x - rx) / denominator;

        frontLeftMotor.setPower(frontLeftPower);
        backLeftMotor.setPower(backLeftPower);
        frontRightMotor.setPower(frontRightPower);
        backRightMotor.setPower(backRightPower);
    }

    public void resetEncoders() {
        frontLeftMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        frontLeftMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
    }
    public void motorSetPower(double power) {
        this.frontLeftMotor.setPower(power);
        this.frontRightMotor.setPower(power);
        this.backLeftMotor.setPower(power);
        this.backRightMotor.setPower(power);
    }

    private final double TICKS_PER_CENTIMER = 350;
    public double ticksToCentimeters(double ticks) {
        return ticks/TICKS_PER_CENTIMER;
    }
    private boolean isRunning = false;
    private double travelledDistance;
    public boolean runStraight(double goalDistance, double motorPower) {
        travelledDistance = Math.abs(ticksToCentimeters(frontLeftMotor.getCurrentPosition()));
        if (!isRunning) {
            resetEncoders();
            isRunning = true;
            motorSetPower(motorPower);
            return true;
        }
        if (travelledDistance < Math.abs(goalDistance)) {
            return true;
        }
        if (travelledDistance >= Math.abs(goalDistance)) {
            motorSetPower(0);
            isRunning = false;
            return false;
        }
        return false;
    }
}