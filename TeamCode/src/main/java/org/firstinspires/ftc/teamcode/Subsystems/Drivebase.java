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
        this.frontLeftMotor = hardwareMap.get(DcMotor.class, "front_left");
        this.frontRightMotor = hardwareMap.get(DcMotor.class, "front_right");
        this.backLeftMotor = hardwareMap.get(DcMotor.class, "back_left");
        this.backRightMotor = hardwareMap.get(DcMotor.class, "back_right");

        this.frontRightMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        this.frontLeftMotor.setDirection(DcMotorSimple.Direction.REVERSE);// double check if these are correct motors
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

    public void motorSetPower(double flPower, double frPower, double blPower, double brPower) {
        this.frontLeftMotor.setPower(flPower);
        this.frontRightMotor.setPower(frPower);
        this.backLeftMotor.setPower(blPower);
        this.backRightMotor.setPower(brPower);
    }

    public void motorAllSetPower(double power) {
        motorSetPower(power, power, power, power);
    }

    public void motorAllStop() {
        motorAllSetPower(0);
    }

    private final double TICKS_PER_CENTIMETER = 3651/283;
    public double ticksToCentimeters(double ticks) {
        return ticks/ TICKS_PER_CENTIMETER;
    }
    private boolean isRunning1 = false;
    public boolean runStraight(double goalDistance, double motorPower) {
        double travelledDistance = Math.abs(ticksToCentimeters(frontLeftMotor.getCurrentPosition()));
        if (!isRunning1) {
            isRunning1 = true;
            resetEncoders();
            motorAllSetPower(motorPower);
            return true;
        }
        if (travelledDistance < Math.abs(goalDistance)) {
            return true;
        }
        if (travelledDistance >= Math.abs(goalDistance)) {
            motorAllSetPower(0);
            isRunning1 = false;
            return false;
        }
        return false;
    }

    private boolean isRunning2 = false;
    public boolean strafeRight(double goalDistance, double rightMotorPower) {
        double travelledDistance = Math.abs(ticksToCentimeters(frontLeftMotor.getCurrentPosition()));
        if (!isRunning2) {
            isRunning2 = true;
            resetEncoders();
            motorSetPower(rightMotorPower, -rightMotorPower, -rightMotorPower, rightMotorPower);
            return true;
        }
        if (travelledDistance < Math.abs(goalDistance)) {
            return true;
        }
        if (travelledDistance >= Math.abs(goalDistance)) {
            isRunning2 = false;
            motorAllSetPower(0);
            return false;
        }
        return false;
    }

    private boolean isRunning3 = false;
    public boolean rotateClockwise(double goalDistance, double clockwiseMotorPower) {
        double travelledDistance = Math.abs(ticksToCentimeters(frontLeftMotor.getCurrentPosition()));
        if (!isRunning3) {
            isRunning3 = true;
            resetEncoders();
            motorSetPower(clockwiseMotorPower, -clockwiseMotorPower, clockwiseMotorPower, -clockwiseMotorPower);
            return true;
        }
        if (travelledDistance < Math.abs(goalDistance)) {
            return true;
        }
        if (travelledDistance >= Math.abs(goalDistance)) {
            isRunning3 = false;
            motorAllSetPower(0);
            return false;
        }
        return false;
    }
}