package org.firstinspires.ftc.teamcode.TeleOp;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;


@TeleOp (name = "DellaTeleOp(Backup)")
public class DellaTeleOp extends LinearOpMode {
    private DcMotorEx Shooter;

    private DcMotorEx Intake;
    private DcMotorEx Funnel2;

    private DcMotor fRight;
    private DcMotor fLeft;
    private DcMotor bRight;
    private DcMotor bLeft;

    private boolean wasUpPressed = false;
    private boolean wasDownPressed = false;

    private int power = 1350;

    public void runOpMode(){

        Intake = hardwareMap.get(DcMotorEx.class, "intake");
        Intake.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        Intake.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        Intake.setDirection(DcMotor.Direction.REVERSE);

        Funnel2 = hardwareMap.get(DcMotorEx.class, "funnel2");

        Shooter = hardwareMap.get(DcMotorEx.class, "shooter");
        Shooter.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        Shooter.setDirection(DcMotorSimple.Direction.REVERSE);
        Shooter.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);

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
//----------------INTAKE--------------------

            Intake.setVelocity(gamepad2.left_stick_y*500);

//----------------SHOOTER---------------------
/*            if (gamepad2.dpad_up && !wasUpPressed) {
                power += 50; // Increase power by 50
            }
            // Update the tracking variable to remember this frame's state
            wasUpPressed = gamepad2.dpad_up;

            // --- DPAD DOWN LOGIC ---
            if (gamepad2.dpad_down && !wasDownPressed && (power-50 != 0)) {
                power -= 50; // Decrease power by 50
            }

            wasDownPressed = gamepad2.dpad_down; */

            if (gamepad2.right_bumper){
                Shooter.setVelocity(power);
            } else{
                Shooter.setVelocity(0);
            }

//----------------FUNNEL WHEELS-------------------
            if (gamepad2.a) {
                Funnel2.setVelocity(1000);

            } else{
                Funnel2.setPower(0);

            }

//----------------DRIVE-------------------
            double drive;
            double strafe;
            double rotation;
            drive = gamepad1.left_stick_y;
            strafe = gamepad1.left_stick_x;
            rotation = gamepad1.right_stick_x;

            double slugPower;

            if (gamepad1.left_bumper){
                slugPower = 0.5;
            } else {
                slugPower = 1;
            }

            fRight.setPower((drive+rotation+strafe)*slugPower);
            fLeft.setPower((drive-rotation-strafe)*slugPower);
            bRight.setPower((drive+rotation-strafe)*slugPower);
            bLeft.setPower((drive-rotation+strafe)*slugPower);

            telemetry.addData("Shooter Power goal: ", power);
            telemetry.addData("Modded Power target: ", (power * gamepad2.right_stick_y));

            telemetry.addData("Curent Shooter Power: ", Shooter.getPower());
            telemetry.update();
        }
    }
}