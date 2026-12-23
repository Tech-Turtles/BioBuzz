package org.firstinspires.ftc.teamcode.robot;

import static com.qualcomm.robotcore.hardware.Servo.Direction.REVERSE;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.configuration.typecontainers.MotorConfigurationType;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class Hardware {

    // HARDWARE DECLARATIONS
    // Declare drive motors
    public DcMotorEx frontLeftDrive, frontRightDrive, rearLeftDrive, rearRightDrive;

    // declare system motors
    public DcMotorEx intakeMotor, kickupMotor, shooterMotor;

    public Servo turretServo;

    // Declare IMU
    public IMU imu;

    // HARDWARE NAMES
    // Define drive motor names
    private static final String frontLeftDriveName = "frontLeftDrive";
    private static final String frontRightDriveName = "frontRightDrive";
    private static final String rearLeftDriveName = "rearLeftDrive";
    private static final String rearRightDriveName = "rearRightDrive";

    // Intake motor

    private static final String intakeMotorName = "intakeMotor";

    // Shooter motor

    private static final String shooterMotorName = "shooterMotor";

    // Transfer motor
    private static final String kickupMotorName = "kickupMotor";

    // turret servo
    private static final String turretServoName = "turretServo";

    // IMU name
    public static final String imuName = "imu";

    // Positioning of IMU
    private static final RevHubOrientationOnRobot.LogoFacingDirection imuLogoDirection = RevHubOrientationOnRobot.LogoFacingDirection.BACKWARD;
    private static final RevHubOrientationOnRobot.UsbFacingDirection imuUsbDirection = RevHubOrientationOnRobot.UsbFacingDirection.UP;
    private static final IMU.Parameters imuPositioning = new IMU.Parameters(new RevHubOrientationOnRobot(imuLogoDirection, imuUsbDirection));

        // Simple unit selection
    DistanceUnit unit = DistanceUnit.MM;

    // CONSTRUCTOR
    public Hardware(HardwareMap map) {
        // HARDWARE DEFINITIONS

        // Define drive motors
        frontLeftDrive = map.get(DcMotorEx.class, Hardware.frontLeftDriveName);
        frontRightDrive = map.get(DcMotorEx.class, Hardware.frontRightDriveName);
        rearLeftDrive = map.get(DcMotorEx.class, Hardware.rearLeftDriveName);
        rearRightDrive = map.get(DcMotorEx.class, Hardware.rearRightDriveName);

        // Define intake motor
        intakeMotor = map.get(DcMotorEx.class, Hardware.intakeMotorName);
        intakeMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        // Define shooter motor
        shooterMotor = map.get(DcMotorEx.class, Hardware.shooterMotorName);

        // Define transfer motor
        kickupMotor = map.get(DcMotorEx.class, Hardware.kickupMotorName);

        // def kicker servo
        //turretServo = map.get(Servo.class, Hardware.turretServoName);

        // get IMU
        imu = map.get(IMU.class, Hardware.imuName);

        // HARDWARE CONFIGURATIONS

        // Select motors to reverse (might need to change based on how we mount our motors)
        rearRightDrive.setDirection(DcMotorSimple.Direction.REVERSE);
        frontRightDrive.setDirection(DcMotorSimple.Direction.REVERSE);

        // Establish motor modes (run without encoder for now)
        frontLeftDrive.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        frontRightDrive.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        rearLeftDrive.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        rearRightDrive.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        // Set motor zero power behaviour
        frontLeftDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        frontRightDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rearLeftDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rearRightDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        // Setup intake motor
        intakeMotor.setDirection(DcMotorSimple.Direction.FORWARD);
        intakeMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        // Setup shooter mode
        shooterMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        shooterMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        shooterMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        // Setup transfer servo
        kickupMotor.setDirection(DcMotorSimple.Direction.REVERSE);

        // Configure shooter
        MotorConfigurationType shooterType = shooterMotor.getMotorType().clone();
        // Set TPR and max RPM
        shooterType.setTicksPerRev(28);
        shooterType.setMaxRPM(6000);
        // Set up configuration
        shooterMotor.setMotorType(shooterType);

        // Setup IMU positioning
        imu.initialize(imuPositioning);
    }
}
