package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Robot {
    private Drivebase drivebase;
    private Intake intake;
    private Shooter shooter;
    public Robot(HardwareMap hardwareMap) {
        this.drivebase = new Drivebase(hardwareMap);
//        this.intake = new Intake(hardwareMap);
//        this.shooter = new Shooter(hardwareMap);
    }
    public void update(Gamepad gamepad1) {
        this.drivebase.controlWheelsUpdate(gamepad1);
//        this.intake.update(gamepad1);
//        this.shooter.update(gamepad1);
    }
    public Drivebase getDrivebase() {
        return this.drivebase;
    }
    public Intake getIntake() {
        return this.intake;
    }
}
