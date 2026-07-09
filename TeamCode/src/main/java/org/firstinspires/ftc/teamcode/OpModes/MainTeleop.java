package org.firstinspires.ftc.teamcode.OpModes;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;


import org.firstinspires.ftc.teamcode.Subsystems.Drivebase;

@TeleOp(name = "mainTeleop")
public class MainTeleop extends LinearOpMode {
    private Drivebase drivebase;

    @Override
    public void runOpMode() {
        drivebase = new Drivebase(hardwareMap);
        waitForStart();
        while (opModeIsActive()) {
            drivebase.controlWheelsUpdate(gamepad1);
        }
    }
}
