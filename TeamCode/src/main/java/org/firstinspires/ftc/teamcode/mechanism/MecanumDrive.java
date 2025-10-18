package org.firstinspires.ftc.teamcode.mechanism;

import androidx.core.view.accessibility.AccessibilityManagerCompat;

import com.qualcomm.hardware.bosch.BNO055IMU;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import  com.qualcomm.robotcore.hardware.DcMotor;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

public class MecanumDrive {
    private DcMotor TopLeftMotor, BottomLeftMotor, TopRightMotor, BottomRightMotor;
    private IMU imu;



    public void init(HardwareMap hwMap) {
        TopLeftMotor = hwMap.get(DcMotor.class, "TopLeftMotor");
        BottomLeftMotor = hwMap.get(DcMotor.class, "BottomLeftMotor");
        TopRightMotor = hwMap.get(DcMotor.class, "TopRightMotor");
        BottomRightMotor = hwMap.get(DcMotor.class, "BottomRightMotor");

        TopLeftMotor.setDirection(DcMotor.Direction.REVERSE);
        BottomLeftMotor.setDirection(DcMotor.Direction.REVERSE);

        TopLeftMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        BottomLeftMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        TopRightMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        BottomRightMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        imu = hwMap.get(IMU.class, "imu");

        RevHubOrientationOnRobot RevOrientation = new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.DOWN,
                RevHubOrientationOnRobot.UsbFacingDirection.LEFT);
        //🐥
        imu.initialize(new IMU.Parameters(RevOrientation));
    }
    public void drive(double forward, double strafe, double rotate) {
        double TopLeftPower =  forward + strafe + rotate;
        double BottomLeftPower = forward - strafe + rotate;
        double TopRightPower = forward - strafe - rotate;
        double BottomRightPower = forward + strafe - rotate;

        double maxPower = 1.0;
        double maxSpeed = 1.0;

        maxPower = Math.max(maxPower, Math.abs(TopLeftPower));
        maxPower = Math.max(maxPower, Math.abs(BottomLeftPower));
        maxPower = Math.max(maxPower, Math.abs(TopRightPower));
        maxPower = Math.max(maxPower, Math.abs(BottomRightPower));

        TopLeftMotor.setPower(maxSpeed * (TopLeftPower / maxPower));
        BottomLeftMotor.setPower(maxSpeed * (BottomLeftPower / maxPower));
        TopRightMotor.setPower(maxSpeed * (TopRightPower / maxPower));
        BottomRightMotor.setPower(maxSpeed * (BottomRightPower / maxPower));
    }

    public void driveFieldRelative(double forward, double strafe, double rotate) {
        double theta = Math.atan2(forward, strafe);
        double r = Math.hypot(strafe, forward);

        theta = AngleUnit.normalizeRadians(theta -
                imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.RADIANS));

        double newForward = r * Math.sin(theta);
        double newStrafe = r * Math.cos(theta);

        this.drive(newForward, newStrafe);
    }

    private void drive(double newForward, double newStrafe) {
    }
}



