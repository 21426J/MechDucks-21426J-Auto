package org.firstinspires.ftc.teamcode.TeleOp;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@TeleOp (name = "DaisyTeleOp(Backup)")
public class DaisyTeleOp extends LinearOpMode {
    private DcMotorEx shooter;
    private DcMotor intake;
    private DcMotor funnel;
    private DcMotor fRight, fLeft, bRight, bLeft;
    private boolean wasUpPressed = false;
    private boolean wasDownPressed = false;




    private int power = 1150;

    public void runOpMode(){
        shooter = hardwareMap.get(DcMotorEx.class, "shooter");
        shooter.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        shooter.setDirection(DcMotorSimple.Direction.FORWARD);
        shooter.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        intake = hardwareMap.get(DcMotor.class, "intake");
        intake.setDirection(DcMotor.Direction.FORWARD);
        funnel = hardwareMap.get(DcMotor.class, "funnel");
        funnel.setDirection(DcMotorSimple.Direction.REVERSE);
        fRight= hardwareMap.get(DcMotor.class,"fRight");
        fLeft= hardwareMap.get(DcMotor.class,"fLeft");
        bRight= hardwareMap.get(DcMotor.class,"bRight");
        bLeft= hardwareMap.get(DcMotor.class,"bLeft");

        fRight.setDirection(DcMotor.Direction.REVERSE);
        fLeft.setDirection(DcMotor.Direction.FORWARD);
        bRight.setDirection(DcMotor.Direction.REVERSE);
        bLeft.setDirection(DcMotor.Direction.FORWARD);

        waitForStart();
        while (opModeIsActive()){
            if (gamepad2.left_bumper) {
                intake.setPower(.7);

            }
            else{
                intake.setPower(0);

            }
//----------------SHOOTER--------------------
            //---DPAD UP PRESSED BUTTON LOGIC---
            if (gamepad2.dpad_up && !wasUpPressed) {
                power += 100; // Increase power by 100
            }
            // Update the tracking variable to remember this frame's state
            wasUpPressed = gamepad2.dpad_up;

            // --- DPAD DOWN PRESSED BUTTON LOGIC ---
            if (gamepad2.dpad_down && !wasDownPressed) {
                power -= 100; // Decrease power by 100
            }
            wasDownPressed = gamepad2.dpad_down;

            //---SHOOTER BUTTONS---
            if (gamepad2.right_bumper) {
                shooter.setVelocity(power);
            } else {
                shooter.setVelocity(0);
            }

//----------------FUNNEL WHEELS-------------------
            if (gamepad2.a) {
                funnel.setPower(1);
            }
            else {
                funnel.setPower(0);
            }
//----------------DRIVE-------------------
            double drive = gamepad1.left_stick_y;
            double strafe = gamepad1.left_stick_x;
            double rotation = gamepad1.right_stick_x;

            fRight.setPower(drive + rotation + strafe);
            fLeft.setPower(drive - rotation - strafe);
            bRight.setPower(drive + rotation - strafe);
            bLeft.setPower(drive - rotation + strafe);

            telemetry.addData("Shooter Target Power: ", power);
            telemetry.addData("Shooter Current Power: ", shooter.getVelocity());

            telemetry.update();
        }
    }
}