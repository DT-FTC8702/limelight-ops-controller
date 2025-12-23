package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import java.util.List;

/**
 * TagFinder with AprilTag ID Filtering - FTC DECODE Game 2025
 *
 * This version includes filtering to only target your alliance's goal:
 * - Blue Alliance: Tag ID 20
 * - Red Alliance: Tag ID 24
 * - Ignores Obelisk tags (21, 22, 23)
 *
 * Key improvements:
 * - Alliance-specific tag targeting
 * - Wrong tag detection and warnings
 * - Camera offset compensation for off-center mounting
 * - Proportional control for smooth alignment
 * - Comprehensive telemetry feedback
 */
public class TagFinder_WITH_TAG_FILTERING {
    private Limelight3A limelight;
    private Telemetry telemetry;

    // Tunable parameters - adjust these for your robot
    // Proportional gain for strafing (horizontal alignment)
    public static double kP_STRAFE = 0.02;

    // Proportional gain for forward/backward movement (distance alignment)
    public static double kP_FORWARD = 0.015;

    // Minimum error threshold - robot won't move if error is smaller than this
    public static double ALIGNMENT_TOLERANCE_DEGREES = 1.0;

    // Maximum motor correction power (0.0 to 1.0)
    public static double MAX_CORRECTION_POWER = 0.3;

    // AprilTag pipeline number in Limelight configuration
    public static int APRILTAG_PIPELINE = 8;

    // Camera mounting offset compensation (in degrees)
    // CAMERA MOUNTED 3.5 INCHES TO THE LEFT OF FLYWHEEL (when viewing from behind robot)
    // At 60 inches shooting distance: atan(3.5 / 60) × 57.3 = 3.34°
    // Positive because camera is LEFT of center (compensate RIGHT)
    //
    // Distance-specific offsets:
    // - At 60 inches (2.5 tiles): +3.34°
    // - At 72 inches (3.0 tiles): +2.78°
    // - At 48 inches (2.0 tiles): +4.17°
    //
    // Formula: offset_degrees = +atan(3.5 / distance_inches) × 57.3
    public static double CAMERA_OFFSET_TX_DEGREES = 3.34;  // For 60 inch shooting distance

    // Target AprilTag ID - CRITICAL FOR DECODE GAME
    // Blue Alliance: 20
    // Red Alliance: 24
    // DO NOT use 21, 22, 23 (those are obelisk tags - not for navigation)
    // This should be set by your OpMode based on alliance color
    public static int TARGET_TAG_ID = 20;  // Default to blue, change in OpMode

    /**
     * Constructor - initializes the Limelight camera
     *
     * CAMERA MOUNTING: Sideways orientation with USB-C port facing UP
     * IMPORTANT: Configure camera orientation in Limelight web interface:
     * 1. Connect to limelight.local:5800
     * 2. Go to Settings tab
     * 3. Set "Camera Orientation" to 90° (or "Portrait - USB Up")
     * 4. Save settings and reboot Limelight
     *
     * @param hardwareMap The robot's hardware map from the OpMode
     * @param telemetry The telemetry object for driver station output
     */
    public TagFinder_WITH_TAG_FILTERING(HardwareMap hardwareMap, Telemetry telemetry) {
        this.telemetry = telemetry;

        // Initialize Limelight hardware
        limelight = hardwareMap.get(Limelight3A.class, "Limelight");

        // Set polling rate to 100Hz for responsive updates
        limelight.setPollRateHz(100);

        // Start the Limelight
        limelight.start();

        // Switch to AprilTag detection pipeline
        limelight.pipelineSwitch(APRILTAG_PIPELINE);

        telemetry.addData("TagFinder", "Initialized");
        telemetry.addData("Target Tag ID", TARGET_TAG_ID);
        telemetry.addData("Camera Offset", CAMERA_OFFSET_TX_DEGREES + "°");
        telemetry.update();
    }

    /**
     * Find and calculate motor corrections to align with detected AprilTag
     * This version filters by tag ID to ensure correct goal targeting
     *
     * @return double array [leftFront, leftRear, rightFront, rightRear] motor corrections
     */
    public double[] find() {
        LLResult result = limelight.getLatestResult();

        double strafeCorrection = 0;
        double forwardCorrection = 0;

        if (result != null && result.isValid()) {
            // Check if we have fiducial (AprilTag) results
            List<LLResultTypes.FiducialResult> fiducials = result.getFiducialResults();

            if (fiducials == null || fiducials.isEmpty()) {
                telemetry.addData("AprilTag", "NO FIDUCIAL DETECTED");
                return new double[]{0, 0, 0, 0};
            }

            // Get the first detected tag
            LLResultTypes.FiducialResult detectedTag = fiducials.get(0);
            int detectedTagId = (int) detectedTag.getFiducialId();

            // CRITICAL: Filter by tag ID
            if (detectedTagId != TARGET_TAG_ID) {
                telemetry.addData("AprilTag", "WRONG TAG DETECTED!");
                telemetry.addData("Detected ID", detectedTagId);
                telemetry.addData("Target ID", TARGET_TAG_ID);

                // Provide specific warnings
                if (detectedTagId == 20) {
                    telemetry.addData("Warning", ">>> SEEING BLUE GOAL <<<");
                } else if (detectedTagId == 24) {
                    telemetry.addData("Warning", ">>> SEEING RED GOAL <<<");
                } else if (detectedTagId >= 21 && detectedTagId <= 23) {
                    telemetry.addData("Warning", ">>> SEEING OBELISK TAG <<<");
                    telemetry.addData("Action", "Reposition robot to see goal");
                } else {
                    telemetry.addData("Warning", "Unknown tag ID");
                }

                return new double[]{0, 0, 0, 0};  // Return no corrections
            }

            // Correct tag detected - proceed with alignment
            telemetry.addData("AprilTag", "CORRECT TAG - ID " + detectedTagId);

            // TX: Horizontal offset in degrees (-29.8 to 29.8)
            double txRaw = result.getTx();

            // Apply camera mounting offset compensation
            double tx = txRaw + CAMERA_OFFSET_TX_DEGREES;

            // TY: Vertical offset in degrees (-24.85 to 24.85)
            double ty = result.getTy();

            // TA: Target area as percentage of image (0-100)
            double ta = result.getTa();

            // Apply dead zone to prevent micro-adjustments and oscillation
            if (Math.abs(tx) > ALIGNMENT_TOLERANCE_DEGREES) {
                strafeCorrection = -tx * kP_STRAFE;
            }

            if (Math.abs(ty) > ALIGNMENT_TOLERANCE_DEGREES) {
                forwardCorrection = ty * kP_FORWARD;
            }

            // Clamp corrections to maximum allowed power
            strafeCorrection = Math.max(-MAX_CORRECTION_POWER,
                                       Math.min(MAX_CORRECTION_POWER, strafeCorrection));
            forwardCorrection = Math.max(-MAX_CORRECTION_POWER,
                                        Math.min(MAX_CORRECTION_POWER, forwardCorrection));

            // Provide feedback to driver
            telemetry.addData("TX Raw (camera)", "%.2f deg", txRaw);
            telemetry.addData("TX Compensated", "%.2f deg", tx);
            if (CAMERA_OFFSET_TX_DEGREES != 0.0) {
                telemetry.addData("Camera Offset", "%.2f deg", CAMERA_OFFSET_TX_DEGREES);
            }
            telemetry.addData("TY (vertical)", "%.2f deg", ty);
            telemetry.addData("TA (area)", "%.2f%%", ta);
            telemetry.addData("Strafe Correction", "%.3f", strafeCorrection);
            telemetry.addData("Forward Correction", "%.3f", forwardCorrection);

            // Check if aligned
            boolean aligned = Math.abs(tx) < ALIGNMENT_TOLERANCE_DEGREES &&
                            Math.abs(ty) < ALIGNMENT_TOLERANCE_DEGREES;
            telemetry.addData("ALIGNED", aligned ? "YES - READY TO SHOOT" : "NO");

        } else {
            // No valid target detected
            telemetry.addData("AprilTag", "NO TARGET");
            telemetry.addData("Status", "Move robot to face goal");
        }

        // Calculate mecanum drive motor powers
        double leftFrontMotor = forwardCorrection + strafeCorrection;
        double leftRearMotor = forwardCorrection - strafeCorrection;
        double rightFrontMotor = -forwardCorrection + strafeCorrection;
        double rightRearMotor = -forwardCorrection - strafeCorrection;

        return new double[]{leftFrontMotor, leftRearMotor, rightFrontMotor, rightRearMotor};
    }

    /**
     * Check if robot is aligned with the CORRECT target
     *
     * @return true if aligned within tolerance with correct tag, false otherwise
     */
    public boolean isAligned() {
        LLResult result = limelight.getLatestResult();

        if (result != null && result.isValid()) {
            // Check tag ID first
            List<LLResultTypes.FiducialResult> fiducials = result.getFiducialResults();
            if (fiducials == null || fiducials.isEmpty()) {
                return false;
            }

            int detectedTagId = (int) fiducials.get(0).getFiducialId();
            if (detectedTagId != TARGET_TAG_ID) {
                return false;  // Wrong tag, not aligned
            }

            // Correct tag - check alignment
            double tx = result.getTx() + CAMERA_OFFSET_TX_DEGREES;
            double ty = result.getTy();

            return Math.abs(tx) < ALIGNMENT_TOLERANCE_DEGREES &&
                   Math.abs(ty) < ALIGNMENT_TOLERANCE_DEGREES;
        }

        return false;
    }

    /**
     * Get the current horizontal offset from target (with compensation)
     *
     * @return Compensated TX value in degrees, or 0 if no target or wrong tag
     */
    public double getHorizontalOffset() {
        LLResult result = limelight.getLatestResult();

        if (result != null && result.isValid()) {
            // Check if correct tag
            List<LLResultTypes.FiducialResult> fiducials = result.getFiducialResults();
            if (fiducials != null && !fiducials.isEmpty()) {
                int detectedTagId = (int) fiducials.get(0).getFiducialId();
                if (detectedTagId == TARGET_TAG_ID) {
                    return result.getTx() + CAMERA_OFFSET_TX_DEGREES;
                }
            }
        }

        return 0;
    }

    /**
     * Get the current vertical offset from target
     *
     * @return TY value in degrees, or 0 if no target or wrong tag
     */
    public double getVerticalOffset() {
        LLResult result = limelight.getLatestResult();

        if (result != null && result.isValid()) {
            // Check if correct tag
            List<LLResultTypes.FiducialResult> fiducials = result.getFiducialResults();
            if (fiducials != null && !fiducials.isEmpty()) {
                int detectedTagId = (int) fiducials.get(0).getFiducialId();
                if (detectedTagId == TARGET_TAG_ID) {
                    return result.getTy();
                }
            }
        }

        return 0;
    }

    /**
     * Get the detected tag ID (for debugging)
     *
     * @return Tag ID, or -1 if no tag detected
     */
    public int getDetectedTagId() {
        LLResult result = limelight.getLatestResult();

        if (result != null && result.isValid()) {
            List<LLResultTypes.FiducialResult> fiducials = result.getFiducialResults();
            if (fiducials != null && !fiducials.isEmpty()) {
                return (int) fiducials.get(0).getFiducialId();
            }
        }

        return -1;  // No tag detected
    }

    /**
     * Check if seeing the correct alliance goal
     *
     * @return true if correct tag visible, false otherwise
     */
    public boolean isCorrectTagVisible() {
        return getDetectedTagId() == TARGET_TAG_ID;
    }
}
