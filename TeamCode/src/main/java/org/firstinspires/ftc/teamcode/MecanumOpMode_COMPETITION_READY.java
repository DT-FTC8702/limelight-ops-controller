/* Copyright (c) 2017 FIRST. All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without modification,
 * are permitted (subject to the limitations in the disclaimer below) provided that
 * the following conditions are met:
 *
 * Redistributions of source code must retain the above copyright notice, this list
 * of conditions and the following disclaimer.
 *
 * Redistributions in binary form must reproduce the above copyright notice, this
 * list of conditions and the following disclaimer in the documentation and/or
 * other materials provided with the distribution.
 *
 * Neither the name of FIRST nor the names of its contributors may be used to endorse or
 * promote products derived from this software without specific prior written permission.
 *
 * NO EXPRESS OR IMPLIED LICENSES TO ANY PARTY'S PATENT RIGHTS ARE GRANTED BY THIS
 * LICENSE. THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS
 * "AS IS" AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO,
 * THE IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE
 * ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT OWNER OR CONTRIBUTORS BE LIABLE
 * FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL
 * DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR
 * SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER
 * CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY,
 * OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE
 * OF THIS SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */

package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.util.Range;

/**
 * COMPETITION-READY TeleOp with Gamepad Alliance Selection
 *
 * NO CODE CHANGES NEEDED BETWEEN MATCHES!
 *
 * ALLIANCE SELECTION (During Init, BEFORE pressing START):
 *   D-Pad UP = Blue Alliance (Tag 20)
 *   D-Pad DOWN = Red Alliance (Tag 24)
 *   Press A or B to confirm selection
 *
 * CONTROLS (During Match):
 * Gamepad 1 (Driver):
 *   Left Stick Y: Forward/Backward
 *   Left Stick X: Strafe Left/Right
 *   Right Stick X: Rotate
 *   Right Bumper: Half speed mode
 *   B Button: Auto-align to AprilTag
 *   Left Bumper: Open window servos
 *   A Button: Close window servos
 *
 * Gamepad 2 (Operator):
 *   A: Launch power - Close range
 *   Y: Launch power - Far range
 *   B: Launch power - Super close
 *   X: Launcher off
 *   D-Pad Left: Intake
 *   D-Pad Right: Spit out
 *   D-Pad Up: Lift
 */
@TeleOp(name="COMPETITION READY - AUTO SELECT ALLIANCE", group="TeleOp")
public class MecanumOpMode_COMPETITION_READY extends LinearOpMode {

    // Declare OpMode members
    private final ElapsedTime runtime = new ElapsedTime();
    private DcMotor leftRearDrive = null;
    private DcMotor leftFrontDrive = null;
    private DcMotor rightRearDrive = null;
    private DcMotor rightFrontDrive = null;

    private DcMotor Intake = null;
    private DcMotorEx Launcher = null;
    private Servo Lift = null;
    private CRServo Loader = null;
    private Servo window_opener_1 = null;
    private Servo window_opener_2 = null;

    // Limelight AprilTag alignment system
    private TagFinder_WITH_TAG_FILTERING tagFinder = null;

    // Control mode flags
    private boolean autoAlignActive = false;

    // Alliance selection - chosen during init via gamepad
    private boolean isBlueAlliance = true;  // Default to blue
    private boolean allianceConfirmed = false;
    private String allianceStr = "";  // Store alliance display string

    @Override
    public void runOpMode() {
        telemetry.addData("Status", "Initializing...");
        telemetry.update();

        // Initialize drive motors
        leftFrontDrive  = hardwareMap.get(DcMotor.class, "leftFrontDrive");
        rightFrontDrive = hardwareMap.get(DcMotor.class, "rightFrontDrive");
        leftRearDrive = hardwareMap.get(DcMotor.class, "leftRearDrive");
        rightRearDrive = hardwareMap.get(DcMotor.class, "rightRearDrive");

        // Initialize mechanism motors and servos
        Launcher = hardwareMap.get(DcMotorEx.class, "launcher");
        Intake = hardwareMap.get(DcMotor.class, "intake");
        Lift = hardwareMap.get(Servo.class, "lift");
        Loader = hardwareMap.get(CRServo.class, "loader");
        window_opener_1 = hardwareMap.get(Servo.class, "Window1");
        window_opener_2 = hardwareMap.get(Servo.class, "Window2");

        // Set motor directions for mecanum drive
        leftFrontDrive.setDirection(DcMotor.Direction.REVERSE);
        leftRearDrive.setDirection(DcMotor.Direction.REVERSE);
        rightFrontDrive.setDirection(DcMotor.Direction.FORWARD);
        rightRearDrive.setDirection(DcMotor.Direction.FORWARD);
        Launcher.setDirection(DcMotorSimple.Direction.REVERSE);

        // Set all motors to brake mode for better control
        leftFrontDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        leftRearDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightFrontDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightRearDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        // ===== ALLIANCE SELECTION VIA GAMEPAD =====
        // This happens DURING INIT, before match starts
        selectAllianceDuringInit();

        // Configure TagFinder based on selected alliance
        if (isBlueAlliance) {
            TagFinder_WITH_TAG_FILTERING.TARGET_TAG_ID = 20;  // Blue goal
        } else {
            TagFinder_WITH_TAG_FILTERING.TARGET_TAG_ID = 24;  // Red goal
        }

        // Initialize Limelight with tag filtering
        try {
            tagFinder = new TagFinder_WITH_TAG_FILTERING(hardwareMap, telemetry);
            telemetry.addData("Limelight", "Initialized Successfully");
        } catch (Exception e) {
            telemetry.addData("Limelight", "FAILED TO INITIALIZE");
            telemetry.addData("Error", e.getMessage());
        }

        // Show final configuration
        String allianceStr = isBlueAlliance ? "BLUE (Tag 20)" : "RED (Tag 24)";
        telemetry.addData("", "");
        telemetry.addData("===== READY TO START =====", "");
        telemetry.addData("Alliance", allianceStr);
        telemetry.addData("", "");
        telemetry.addData("Press START", "to begin match");
        telemetry.update();

        // Wait for the game to start (driver presses START)
        waitForStart();
        runtime.reset();

        // Main TeleOp loop
        while (opModeIsActive()) {
            // ===== GAMEPAD 1: DRIVER CONTROLS =====

            // Read joystick inputs
            double forward = gamepad1.left_stick_y;
            double strafe = gamepad1.left_stick_x;
            double rotation = gamepad1.right_stick_x;

            // Speed control
            double speedMultiplier = gamepad1.right_bumper ? 0.5 : 1.0;

            // Auto-alignment control
            boolean autoAlignButton = gamepad1.b;

            // Window servo controls
            boolean windowOpen = gamepad1.left_bumper;
            boolean windowClose = gamepad1.a;

            // ===== GAMEPAD 2: OPERATOR CONTROLS =====

            boolean launchPowerClose = gamepad2.a;
            boolean launchPowerFar = gamepad2.y;
            boolean launchPowerSuperClose = gamepad2.b;
            boolean launchPowerOff = gamepad2.x;
            boolean intake = gamepad2.dpad_left;
            boolean spit_out = gamepad2.dpad_right;
            boolean lift = gamepad2.dpad_up;

            // ===== LIMELIGHT AUTO-ALIGNMENT WITH TAG FILTERING =====

            double[] camMotors = new double[4]; // [FL, RL, FR, RR]

            if (autoAlignButton && tagFinder != null) {
                // Auto-align mode active
                autoAlignActive = true;

                // Get alignment corrections from Limelight
                camMotors = tagFinder.find();

                // Check if we're seeing the correct tag
                if (tagFinder.isCorrectTagVisible()) {
                    // Correct tag visible - adjust manual control based on alignment
                    if (tagFinder.isAligned()) {
                        // Nearly aligned - reduce manual control to resist bumps
                        forward *= 0.1;
                        strafe *= 0.1;
                        rotation *= 0.1;
                    } else {
                        // Far from aligned - allow more manual assistance
                        forward *= 0.3;
                        strafe *= 0.3;
                        rotation *= 0.3;
                    }
                } else {
                    // Wrong tag or no tag - allow full manual control
                    // camMotors are already [0,0,0,0] from find()
                }

            } else {
                // Manual control mode
                autoAlignActive = false;
            }

            // ===== MECANUM DRIVE CALCULATION =====

            // Calculate motor powers using original working equations (matches robot motor configuration)
            double leftFrontPower  = (-forward + rotation + strafe) * speedMultiplier + camMotors[0];
            double rightFrontPower = (forward + rotation + strafe) * speedMultiplier + camMotors[2];
            double leftRearPower   = (-forward + rotation - strafe) * speedMultiplier + camMotors[1];
            double rightRearPower  = (forward + rotation - strafe) * speedMultiplier + camMotors[3];

            // Normalize motor powers to ensure no value exceeds 1.0
            double maxPower = Math.max(
                Math.max(Math.abs(leftFrontPower), Math.abs(leftRearPower)),
                Math.max(Math.abs(rightFrontPower), Math.abs(rightRearPower))
            );

            if (maxPower > 1.0) {
                leftFrontPower /= maxPower;
                leftRearPower /= maxPower;
                rightFrontPower /= maxPower;
                rightRearPower /= maxPower;
            }

            // Clamp all powers to valid range [-1.0, 1.0]
            leftFrontPower = Range.clip(leftFrontPower, -1.0, 1.0);
            leftRearPower = Range.clip(leftRearPower, -1.0, 1.0);
            rightFrontPower = Range.clip(rightFrontPower, -1.0, 1.0);
            rightRearPower = Range.clip(rightRearPower, -1.0, 1.0);

            // Send calculated power to drive motors
            leftFrontDrive.setPower(leftFrontPower);
            rightFrontDrive.setPower(rightFrontPower);
            leftRearDrive.setPower(leftRearPower);
            rightRearDrive.setPower(rightRearPower);

            // ===== MECHANISM CONTROLS =====

            // Window servos
            if (windowOpen) {
                window_opener_1.setPosition(1.0);
                window_opener_2.setPosition(1.0);
            }
            if (windowClose) {
                window_opener_1.setPosition(0.3);
                window_opener_2.setPosition(0.3);
            }

            // Launcher motor with velocity control
            if (launchPowerClose) {
                Launcher.setVelocity(-1250);  // Close range (60 inches / 2.5 tiles)
            } else if (launchPowerFar) {
                Launcher.setVelocity(-1500);  // Far range (back of launch zone)
            } else if (launchPowerSuperClose) {
                Launcher.setVelocity(-1000);  // Super close range
            } else if (launchPowerOff) {
                Launcher.setVelocity(0);      // Turn off
            }

            // Intake system
            if (intake) {
                Intake.setPower(-0.5);
                Loader.setPower(-1.0);
            } else if (spit_out) {
                Intake.setPower(0.5);
                Loader.setPower(1.0);
            } else {
                Intake.setPower(0);
                Loader.setPower(0);
            }

            // Lift servo
            if (lift) {
                Lift.setPosition(0);
            } else {
                Lift.setPosition(1);
            }

            // ===== TELEMETRY =====

            telemetry.addData("Status", "Run Time: " + runtime.toString());

            // Show alliance and mode
            allianceStr = isBlueAlliance ? "BLUE (Tag 20)" : "RED (Tag 24)";
            telemetry.addData("Alliance", allianceStr);
            telemetry.addData("Mode", autoAlignActive ? "AUTO-ALIGN" : "MANUAL");

            // Only show detailed motor info if not in auto-align mode
            if (!autoAlignActive) {
                telemetry.addData("Front Motors", "L:%.2f R:%.2f", leftFrontPower, rightFrontPower);
                telemetry.addData("Rear Motors", "L:%.2f R:%.2f", leftRearPower, rightRearPower);
                telemetry.addData("Speed", speedMultiplier == 0.5 ? "HALF" : "FULL");
            } else {
                // In auto-align mode, show tag detection status
                int detectedTagId = tagFinder.getDetectedTagId();
                if (detectedTagId > 0) {
                    telemetry.addData("Detected Tag", detectedTagId);
                }
            }

            telemetry.update();
        }
    }

    /**
     * Alliance selection during initialization using gamepad
     * This allows drivers to select alliance WITHOUT redeploying code
     *
     * Controls during init:
     * - D-Pad UP = Blue Alliance
     * - D-Pad DOWN = Red Alliance
     * - A or B button = Confirm selection
     */
    private void selectAllianceDuringInit() {
        // Wait for alliance selection
        while (!isStarted() && !isStopRequested() && !allianceConfirmed) {
            // Check gamepad inputs for alliance selection
            if (gamepad1.dpad_up || gamepad2.dpad_up) {
                isBlueAlliance = true;
            }
            if (gamepad1.dpad_down || gamepad2.dpad_down) {
                isBlueAlliance = false;
            }

            // Check for confirmation
            if (gamepad1.a || gamepad1.b || gamepad2.a || gamepad2.b) {
                allianceConfirmed = true;
                // Small delay to prevent accidental double-press
                sleep(300);
            }

            // Display current selection
            telemetry.clearAll();
            telemetry.addData("", "");
            telemetry.addData("===== ALLIANCE SELECTION =====", "");
            telemetry.addData("", "");

            if (isBlueAlliance) {
                telemetry.addData("Selected", ">>> BLUE ALLIANCE <<<");
                telemetry.addData("Target Goal", "BLUE GOAL");
                telemetry.addData("AprilTag ID", "20");
                telemetry.addData("", "");
                telemetry.addData("D-Pad DOWN", "Switch to RED");
            } else {
                telemetry.addData("Selected", ">>> RED ALLIANCE <<<");
                telemetry.addData("Target Goal", "RED GOAL");
                telemetry.addData("AprilTag ID", "24");
                telemetry.addData("", "");
                telemetry.addData("D-Pad UP", "Switch to BLUE");
            }

            telemetry.addData("", "");
            telemetry.addData("Press A or B", "to CONFIRM");
            telemetry.addData("", "");

            if (allianceConfirmed) {
                telemetry.addData("Status", "✓ CONFIRMED");
            } else {
                telemetry.addData("Status", "Waiting for confirmation...");
            }

            telemetry.update();
            sleep(50);  // Small delay to prevent display flickering
        }

        // Final confirmation display
        if (allianceConfirmed) {
            telemetry.clearAll();
            telemetry.addData("", "");
            telemetry.addData("✓ ALLIANCE CONFIRMED ✓", "");
            telemetry.addData("", "");
            allianceStr = isBlueAlliance ? "BLUE (Tag 20)" : "RED (Tag 24)";
            telemetry.addData("Alliance", allianceStr);
            telemetry.addData("", "");
            telemetry.addData("Continuing initialization...", "");
            telemetry.update();
            sleep(1000);  // Show confirmation for 1 second
        }
    }
}
