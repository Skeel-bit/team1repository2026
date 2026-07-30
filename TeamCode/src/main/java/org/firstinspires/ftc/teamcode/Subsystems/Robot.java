package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Robot {
    private Drivebase drivebase;
    private Shooter shooter;
    public Robot(HardwareMap hardwareMap) {
        this.drivebase = new Drivebase(hardwareMap);
//        this.shooter = new Shooter(hardwareMap);
    }
    public void update(Gamepad gamepad1) {
        this.drivebase.controlWheelsUpdate(gamepad1);
//        this.shooter.update(gamepad1);
    }
}
