package org.firstinspires.ftc.teamcode;

import static org.firstinspires.ftc.robotcontroller.external.samples.RobotAutoDriveByTime_Linear.FORWARD_SPEED;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.util.ElapsedTime;

@Autonomous(name = "DriveForwardOnlyAuto", group = "DriveForward")

public class AutoLottaPoints extends LinearOpMode {

    /* Declare OpMode members. */

    private ElapsedTime runtime = new ElapsedTime();

    private DcMotor leftFrontDrive = null;
    private DcMotor leftBackDrive = null;
    private DcMotor rightFrontDrive = null;
    private DcMotor rightBackDrive = null;
    private DcMotorEx launcher = null;
    private DcMotor intake = null;
    private CRServo leftIntakeServo = null;
    private CRServo rightIntakeServo = null;
    private CRServo windmillServo = null;
    static final double BACKWARDS_SPEED = -0.6;
//    static final double FORWARD_SPEED = 0.5;
    static final double TURN_SPEED = 0.5;


    public void runOpMode() {

        // Initialize the drive system variables.
        leftFrontDrive = hardwareMap.get(DcMotor.class, "left_front_drive");
        leftBackDrive = hardwareMap.get(DcMotor.class, "left_back_drive");
        rightFrontDrive = hardwareMap.get(DcMotor.class, "right_front_drive");
        rightBackDrive = hardwareMap.get(DcMotor.class, "right_back_drive");
        intake = hardwareMap.get(DcMotor.class, "intake");
        launcher = hardwareMap.get(DcMotorEx.class, "launcher");
        windmillServo = hardwareMap.get(CRServo.class, "windmillServo");
        leftIntakeServo = hardwareMap.get(CRServo.class, "left_intake_servo");
        rightIntakeServo = hardwareMap.get(CRServo.class, "right_intake_servo");



        // To drive forward, most robots need the motor on one side to be reversed, because the axles point in opposite directions.
        // When run, this OpMode should start both motors driving forward. So adjust these two lines based on your first test drive.
        // Note: The settings here assume direct drive on left and right wheels.  Gear Reduction or 90 Deg drives may require direction flips
        rightFrontDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        leftFrontDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        launcher.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        leftFrontDrive.setDirection(DcMotor.Direction.FORWARD);
        rightFrontDrive.setDirection(DcMotor.Direction.REVERSE);
        leftBackDrive.setDirection(DcMotor.Direction.REVERSE);
        rightBackDrive.setDirection(DcMotor.Direction.REVERSE);
        leftIntakeServo.setDirection(DcMotor.Direction.REVERSE);
        rightIntakeServo.setDirection(DcMotor.Direction.FORWARD);
        windmillServo.setDirection(DcMotor.Direction.REVERSE);


        leftFrontDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightBackDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightFrontDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        leftBackDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        // Send telemetry message to signify robot waiting;
        telemetry.addData("Status", "Ready to run");
        telemetry.update();

        // Wait for the game to start (driver presses START)
        waitForStart();


        // Step through each leg of the path, ensuring that the OpMode has not been stopped along the way.

        // Step 1:  Drive forward for 3 seconds
        runtime.reset();

        // STEP 1: Shoot preloaded 4 balls

        launcher.setPower(1.0);

        // STEP 2: Go Forward underneath the hive
        leftFrontDrive.setPower(1.0);
        rightFrontDrive.setPower(1.0);
        leftBackDrive.setPower(1.0);
        rightBackDrive.setPower(1.0);
        sleep(1500);

        // STEP 3: Turn Left a little (left wheels reverse, right wheels forward) so that you can align with the flower
        leftFrontDrive.setPower(-0.4);
        rightFrontDrive.setPower(0.4);
        leftBackDrive.setPower(-0.4);
        rightBackDrive.setPower(0.4);
        sleep(400); // Short time for a slight turn

        // STEP 4: Go Forward & Run Intake to intake the balls in flower

        leftFrontDrive.setPower(0.4);
        rightFrontDrive.setPower(0.4);
        leftBackDrive.setPower(0.4);
        rightBackDrive.setPower(0.4);

        intake.setPower(1.0);
        leftIntakeServo.setPower(1.0);
        rightIntakeServo.setPower(1.0);

        // STEP 5: Rotate 180 degrees and face the hive

        // Spin clockwise (right)
        leftFrontDrive.setPower(0.5);
        leftBackDrive.setPower(0.5);
        rightFrontDrive.setPower(-0.5);
        rightBackDrive.setPower(-0.5);

        sleep(1500);


// Stop driving before shooting
        leftFrontDrive.setPower(0.0);
        rightFrontDrive.setPower(0.0);
        leftBackDrive.setPower(0.0);
        rightBackDrive.setPower(0.0);

        // STEP 4: Shoot balls into the hive

        launcher.setPower(1.0); // Spin up shooter
        sleep(1000);                // Wait for shooter to reach full speed
        windmillServo.setPower(1.0);  // Feed game piece into shooter
        sleep(1000);
        launcher.setPower(0.0); // Stop shooter
        windmillServo.setPower(0.0);  // Stop feeder/intake


        // STEP 5: Strafe Right towards other flower

        leftFrontDrive.setPower(0.4);
        rightFrontDrive.setPower(-0.4);
        leftBackDrive.setPower(-0.4);
        rightBackDrive.setPower(0.4);
        sleep(1500);


        // STEP 6: Go Forward and intake

        leftFrontDrive.setPower(0.4);
        rightFrontDrive.setPower(0.4);
        leftBackDrive.setPower(0.4);
        rightBackDrive.setPower(0.4);
        sleep(1500);

        intake.setPower(1.0);
        leftIntakeServo.setPower(1.0);
        rightIntakeServo.setPower(1.0);

        sleep(800);

// STEP 8: Move forward and push pollen into the garden

        leftFrontDrive.setPower(1.0);
        rightFrontDrive.setPower(1.0);
        leftBackDrive.setPower(1.0);
        rightBackDrive.setPower(1.0);

        sleep(2000);

        leftBackDrive.setPower(0.0);
        rightBackDrive.setPower(0.0);
        leftFrontDrive.setPower(0);
        rightFrontDrive.setPower(0);
        sleep(1000);
        launcher.setPower(0);
        leftIntakeServo.setPower(0);
        rightIntakeServo.setPower(0);
        intake.setPower(0);
//
        // Step 2:  Spin right for 1.3 seconds
         leftFrontDrive.setPower(TURN_SPEED);
         leftBackDrive.setPower(TURN_SPEED);
        rightFrontDrive.setPower(-TURN_SPEED);
         rightBackDrive.setPower(-TURN_SPEED);
      runtime.reset();
     while (opModeIsActive() && (runtime.seconds() < 1.3)) {
          telemetry.addData("Path", "Leg 2: %4.1f S Elapsed", runtime.seconds());
           telemetry.update();
       }
      //  Step 3:  Drive Backward for 1 Second
        leftFrontDrive.setPower(-FORWARD_SPEED);
     leftBackDrive.setPower(-FORWARD_SPEED);
      rightFrontDrive.setPower(-FORWARD_SPEED);
      rightBackDrive.setPower(-FORWARD_SPEED);
       runtime.reset();
        while (opModeIsActive() && (runtime.seconds() < 1.0)) {
         telemetry.addData("Path", "Leg 3: %4.1f S Elapsed", runtime.seconds());
            telemetry.update();
       }

        // Step 4:  Stop

        telemetry.addData("Path", "Complete");
        telemetry.update();
        sleep(1000);
    }
}

