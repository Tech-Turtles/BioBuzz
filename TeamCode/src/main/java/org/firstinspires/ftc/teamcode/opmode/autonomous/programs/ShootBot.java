package org.firstinspires.ftc.teamcode.opmode.autonomous.programs;

import com.acmerobotics.dashboard.canvas.Canvas;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.sun.tools.javac.code.Attribute;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.opmode.autonomous.AutonomousEx;
import org.firstinspires.ftc.teamcode.systems.digestive.Shooter;
import org.firstinspires.ftc.teamcode.utility.commands.DriveCommand;
import org.firstinspires.ftc.teamcode.utility.handling.Handler;

import java.io.IOException;

import dev.frozenmilk.util.collections.Cons;


@Autonomous(name = "ShootBot", group = "Bot")
public class ShootBot extends AutonomousEx {


    // all matchstates for this auto
    public enum MatchState {
        POSITION,
        SHOOT,
        MANEUVER,
        PARK,
        OVER
    }

    public static class Constants {

        @Config("Shoot Autonomous - Start Constants")
        public static class Start {
            public static double x = 24-9;
            public static double y = 70-9;
            public static double h = Math.toRadians(-90);
        }

        @Config("Shoot Autonomous - Position Constants")
        public static class Position {
            public static double x = 0;
            public static double y = 0.8;
            public static double h = 0;
            public static double t = 0.35;
        }

        @Config("Shoot Autonomous - Shoot Constants")
        public static class Shoot {
            public static double t = 6;
        }

        @Config("Shoot Autonomous - Maneuver Constants")
        public static class Maneuver {
            public static double x = 0.5;
            public static double y = 0;
            public static double h = 0;
            public static double t = 0.9;
        }

        @Config("Shoot Autonomous - Park Constants")
        public static class Park {
            public static double x = 0.1;
            public static double y = 0.5;
            public static double h = 0;
            public static double t = 1.8;
        }
    }

    @Override
    public Pose2D setStart() {
        if (alliance == Alliance.BLUE) {
            return (new Pose2D(DistanceUnit.INCH, Constants.Start.x, Constants.Start.y, AngleUnit.RADIANS, Constants.Start.h));
        } else {
            return (new Pose2D(DistanceUnit.INCH, -Constants.Start.x, -Constants.Start.y, AngleUnit.RADIANS, -Constants.Start.h));
        }
    }

    // to hold matchstate
    public MatchState matchState;

    // setup
    @Override
    public void init() {
        // run parent
        super.init();
        // assuming blue alliance
        // set matchstate
        matchState = MatchState.POSITION;
    }

    // state handling
    @Override
    public void stateMachine() {
        switch (matchState) {
            case POSITION:
                if (timer.seconds() <= Constants.Position.t) {
                    position();
                } else {
                    nextState();
                }
                break;

            case SHOOT:
                if (timer.seconds() <= Constants.Shoot.t) {
                    shoot();
                } else {
                    nextState();
                }
                break;

            case MANEUVER:
                if (timer.seconds() <= Constants.Maneuver.t) {
                    maneuver();
                } else {
                    nextState();
                };
                break;

            case PARK:
                if (timer.seconds() <= Constants.Park.t) {
                    park();
                } else {
                    nextState();
                }
                break;

            case OVER:
                stop();
                break;
        }
    }

    @Override
    public void nextState() {
        // reset timer
        timer.reset();
        // stop all systems
        robot.stopAll();
        // state machine
        switch (matchState) {
            case POSITION:
                // set matchstate to next
                matchState = MatchState.SHOOT;
                // break code
                break;

            case SHOOT:
                // update matchstate
                matchState = MatchState.MANEUVER;
                // break code
                break;

            case MANEUVER:
                matchState = MatchState.PARK;
                break;

            case PARK:
                // update matchstate
                matchState = MatchState.OVER;
                // brk code
                break;
        }
    }

    // actual action logic, not just states or values
    public void position() {
        // dashboard
        dashboard();

        DriveCommand command = new DriveCommand(Constants.Position.x, Constants.Position.y, Constants.Position.h, 1);
        robot.drive.fieldCentric(command, robot.position);

        robot.shooter.run();
    }


    public void shoot() {
        // run intake
        robot.intake.intake(1);
        // run shooter
        robot.shooter.run();
        // smart run the transfer (only if shooter is up to speed)
        robot.kickup.smartRun();
        robot.turret.aimHive(Alliance.BLUE);
        // dashboard
        dashboard();
    }

    public void maneuver() {
        dashboard();
        DriveCommand command = new DriveCommand(Constants.Maneuver.x, Constants.Maneuver.y, Constants.Maneuver.h, 1);
        robot.drive.fieldCentric(command, robot.position);
    }

    public void park() {
        // dashboard
        dashboard();

        DriveCommand command = new DriveCommand(Constants.Park.x, Constants.Park.y, Constants.Park.h, 1);
        robot.drive.fieldCentric(command, robot.position);

    }

    @Override
    public void stop() {
        super.stop();
        // Stop motors
        robot.stopAll();

        // write position to file
        try {
            Handler.writePosition(robot.position);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        try {
            Handler.writeAlliance(alliance);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}


