package org.firstinspires.ftc.teamcode.systems.digestive;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.opmode.OpModeEx;
import org.firstinspires.ftc.teamcode.robot.Robot;

public class Turret {

    Servo turretServo;

    Robot robot;

    @Config("Turret Angles")
    public static class TurretConsts {
        public static double zero_pos = 5 * Math.PI / 4; // turret angle at servo 0 (back-right)
        public static double one_pos  = 3 * Math.PI / 4; // turret angle at servo 1 (back-left)
        public static double center     = Math.PI;       // straight back
        public static double half_range = Math.PI / 4;   // 45 deg each way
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
        Pose2D position = robot.position;
        double heading = -position.getHeading(AngleUnit.RADIANS);

        double dx = target.getX(DistanceUnit.MM) - position.getX(DistanceUnit.MM);
        double dy = target.getY(DistanceUnit.MM) - position.getY(DistanceUnit.MM);

        // angle to target, relative to the robot
        double relative = Math.atan2(dy, dx) - heading;

        // offset from straight back, wrapped to [-pi, pi], then limited
        double offset = AngleUnit.normalizeRadians(relative - TurretConsts.center);
        offset = Math.max(-TurretConsts.half_range, Math.min(TurretConsts.half_range, offset));
        double turretAngle = TurretConsts.center + offset;

        turretServo.setPosition((turretAngle - TurretConsts.zero_pos)
                / (TurretConsts.one_pos - TurretConsts.zero_pos));

        // field angle the turret is really pointing, for the yellow line
        return heading + turretAngle;
    }

    public void aimHive(OpModeEx.Alliance alliance) {
        // def y
        double y = robot.position.getY(DistanceUnit.INCH);
        if (alliance == OpModeEx.Alliance.BLUE) {
            // here, x is negative
            if (y > 0) {
                Pose2D target = new Pose2D(DistanceUnit.INCH, -12.5, 14.5, AngleUnit.RADIANS, 0);
                aim(target);
            } else if (y < 0) {
                Pose2D target = new Pose2D(DistanceUnit.INCH, -12.5, -14.5, AngleUnit.RADIANS, 0);
                aim(target);
            }
        } else if (alliance == OpModeEx.Alliance.RED) {
            // here, x is positive
            if (y > 0) {
                Pose2D target = new Pose2D(DistanceUnit.INCH, 12.5, 14.5, AngleUnit.RADIANS, 0);
                aim(target);
            } else if (y < 0) {
                Pose2D target = new Pose2D(DistanceUnit.INCH, 12.5, -14.5, AngleUnit.RADIANS, 0);
                aim(target);
            }
        }
    }

    public void stop() {
        // stop shooter motor
        turretServo.setPosition(0.5);
    }
}