package org.firstinspires.ftc.teamcode.systems.digestive;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.robot.Robot;

public class Kickup {

    public DcMotorEx kickupMotor;
    public Robot robot;
    @Config("Kickup Speeds")
    public static class KickupSpeeds {
        // transfer speed here
        public static double speed = 0.6;
        public static double threshold = 0.99;
    }


    public Kickup(Robot robot) {
        // define transfer servo
        this.kickupMotor = robot.hardware.kickupMotor;
        // store robot
        this.robot = robot;
    }

    public void run() {
        // run the servo
        kickupMotor.setPower(KickupSpeeds.speed);
    }

    public void out() {
        // run the servo down slowly
        kickupMotor.setPower(-0.5 * KickupSpeeds.speed);
    }

    /**
     * Runs only if the shooter motor is close enough to its target speed
     * @author Brantley
     */

    public void smartRun() {
        if (robot.shooter.getRPM() >= KickupSpeeds.threshold * Shooter.ShooterConsts.speed) {
            run();
        } else {
            stop();
        }
    }

    public void stop() {
        // stop the servo
        kickupMotor.setPower(0);
    }
}
