package org.firstinspires.ftc.teamcode.OpModes;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Subsystems.Drivebase;
import org.firstinspires.ftc.teamcode.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Subsystems.Robot;

@Autonomous(name = "mainAutonomous")
public class MainAutonomous extends LinearOpMode {
    @Override
    public void runOpMode() {
        Robot robot = new Robot(hardwareMap);
        Drivebase drivebase = robot.getDrivebase();
        Intake intake = robot.getIntake();


        waitForStart();
        while (drivebase.runStraight(50, -1)) {// TUNE THESE VALUES A LIL

        };
        while (drivebase.runStraight(100,1)) {; // THESE TOO

        }
    }
}
