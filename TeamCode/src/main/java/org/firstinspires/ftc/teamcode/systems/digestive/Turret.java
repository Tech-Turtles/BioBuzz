package org.firstinspires.ftc.teamcode.systems.digestive;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.robot.Robot;

public class Turret {

    Servo turretServo;

    Robot robot;

    @Config("Turret Angles")
    public static class ShooterConsts {
        // turret 0 input angle (rad)
        public static double zero_pos = 7*Math.PI/4;
        // turret 1 input angle (rad)
        public static double one_pos = 5*Math.PI/4;
    }

    /**
     * Creates a shooter
     * @author Brantley
     * @param robot
     */

    public Turret(Robot robot) {
        // define shooter motor
        turretServo = robot.hardware.turretServo;
        // def robot
        this.robot = robot;
    }

    public double aim(Pose2D target) {
        // def position
        Pose2D position = robot.position;

        // get desired angle
        double angle = Math.atan2(target.getX(DistanceUnit.MM) - position.getX(DistanceUnit.MM), target.getY(DistanceUnit.MM) - position.getX(DistanceUnit.MM));


        return angle;
    }

    public void stop() {
        // stop shooter motor
        turretServo.setPosition(0.5);
    }
}
