package org.firstinspires.ftc.teamcode.robot;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.systems.digestive.Turret;
import org.firstinspires.ftc.teamcode.systems.drive.Drive;
import org.firstinspires.ftc.teamcode.systems.digestive.Intake;
import org.firstinspires.ftc.teamcode.systems.drive.Odometry;
import org.firstinspires.ftc.teamcode.systems.digestive.Shooter;
import org.firstinspires.ftc.teamcode.systems.digestive.Kickup;

public class Robot {
    // robot variable declarations
    public Hardware hardware;

    // system variable declarations
    public Drive drive;
    public Odometry odometry;
    public Intake intake;
    public Shooter shooter;
    public Kickup kickup;

    public Turret turret;

    // declare Pose2D for position
    public Pose2D position;

    // angle for turret
    public double angle;

    public Robot(HardwareMap map, Pose2D start) {
        // define start
        this.position = start;
        this.angle = 0;

        // robot variable definitions
        this.hardware = new Hardware(map);
        // system variable declarations
        this.odometry = new Odometry(this);
        this.drive = new Drive(this);
        this.intake = new Intake(this);
        this.shooter = new Shooter(this);
        this.kickup = new Kickup(this);
        this.turret = new Turret(this);
    }

    /**
     * @author Brantley
     * Stops the wheels and the intake. To be run repeatedly.
     */
    public void stopAll() {
        drive.stop();
        intake.stop();
        shooter.stop();
        kickup.stop();
        turret.stop();
    }
}
