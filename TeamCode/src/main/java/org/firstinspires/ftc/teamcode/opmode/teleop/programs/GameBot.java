package org.firstinspires.ftc.teamcode.opmode.teleop.programs;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.opmode.teleop.TeleOpEx;
import org.firstinspires.ftc.teamcode.systems.digestive.Shooter;

@TeleOp(name = "GameBot", group = "Bot")
public class GameBot extends TeleOpEx {

    @Config("Delete this")
    public static class Constants {
        public static double aim_anyways = -1;
    }

    @Override
    public void loop() {
        // run parent logic
        super.loop();

        // drive code
        robot.drive.fieldCentric(input.getDrive(gamepad1), robot.position);

        // intake code
        robot.intake.smartIntake(input.getIntake(gamepad2));

        // shooter code
        if (input.getShooter(gamepad2)) {
            robot.shooter.run();
        } else {
            robot.shooter.stop();
        }
        robot.kickup.smartRun();

        // rpm code
        if (gamepad2.dpadUpWasPressed()) {
            Shooter.ShooterConsts.speed += 50;
        } else if (input.gamepad2.dpadDownWasPressed()) {
            Shooter.ShooterConsts.speed -= 50;
        }

        // turret code - TESTING TESTING TESTING
        if (gamepad2.right_bumper||(Constants.aim_anyways == 1)) {
            robot.turret.aimHive(alliance);
        } else {
            robot.hardware.turretServo.setPosition(0.5);
        }

        // odometry code
        if (input.getResetPosition(gamepad1)) {
            robot.position = robot.odometry.resetCorner(alliance);
        }
        if (input.gamepad1.dpadDownWasPressed()) {
            robot.position = robot.odometry.resetHive(alliance);
        }
    }

    @Override
    public void dashboard() {
        // run parent logic: draw the robot on the field
        super.dashboard();
    }
}