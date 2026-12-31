package org.firstinspires.ftc.teamcode.systems.digestive;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.robot.Robot;
import org.firstinspires.ftc.teamcode.utility.commands.IntakeCommand;

import dev.frozenmilk.util.collections.Cons;

public class Intake {
    // define the intake motor
    public DcMotorEx intakeMotor;
    public DcMotorEx kickupMotor;

    public Robot robot;

    @Config("Intake Speeds")
    public static class Constants {
        // speed mod
        public static double motorSpeed = 1;

    }

    public Intake(Robot robot) {
        // define intake motor
        intakeMotor = robot.hardware.intakeMotor;
        kickupMotor = robot.hardware.kickupMotor;
    }

    public void smartIntake(IntakeCommand command) {
        if (command.getValidity()) {
            if (command.getPositivity()) {
                intake(command.getValue());
            } else {
                outtake(command.getValue());
            }
        } else {
            stop();
        }
    }

    /**
     * Runs the intake in
     * @author Brantley
     */

    public void intake(double speed) {
        intakeMotor.setPower(Constants.motorSpeed * speed);
        kickupMotor.setPower(-Constants.motorSpeed * speed);
    }

    /**
     * Runs the intake out
     * @author Brantley
     */

    public void outtake(double speed) {
        intakeMotor.setPower(-Constants.motorSpeed * speed);
        kickupMotor.setPower(-Constants.motorSpeed * speed);
    }

    /**
     * Stops the intake motor. Note it does not brake.
     * @author Brantley
     */

    public void stop() {
        intakeMotor.setPower(0);
    }
}
