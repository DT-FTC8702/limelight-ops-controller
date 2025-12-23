# FTC Robot Controller - Limelight Vision System

[![FTC SDK](https://img.shields.io/badge/FTC%20SDK-v11.0-blue)](https://github.com/FIRST-Tech-Challenge/FtcRobotController)
[![Competition](https://img.shields.io/badge/Season-2024--2025%20DECODE-orange)](https://www.firstinspires.org/robotics/ftc)
[![Status](https://img.shields.io/badge/Status-Competition%20Ready-green)](https://github.com)

**Advanced TeleOp control system with Limelight 3A vision-based AprilTag alignment for FTC FIRST Tech Challenge DECODE game (2024-2025 season)**

---

## 📋 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Hardware Requirements](#hardware-requirements)
- [Software Requirements](#software-requirements)
- [Installation](#installation)
- [Quick Start](#quick-start)
- [Usage](#usage)
- [File Structure](#file-structure)
- [Configuration](#configuration)
- [Troubleshooting](#troubleshooting)
- [Team Information](#team-information)
- [Additional Resources](#additional-resources)

---

## 🤖 Overview

This repository contains competition-ready TeleOp code for an FTC mecanum-drive robot featuring:
- **Limelight 3A camera** for AprilTag detection and auto-alignment
- **Alliance-specific targeting** (Blue Tag 20, Red Tag 24)
- **Dynamic alliance selection** during initialization (no code recompilation needed)
- **Smart control blending** between manual and automatic alignment
- **Proportional control** for smooth, accurate goal alignment

### Robot Capabilities

- **Mecanum 4-wheel drive** with field-centric controls
- **Vision-based auto-alignment** to goal AprilTags
- **Variable-speed launcher** with 3 distance presets
- **Intake/loader system** for game piece manipulation
- **Servo-controlled mechanisms** (lift, window openers)

### Game Context

Designed for the **FTC 2024-2025 DECODE game**, this code enables:
- Automatic alignment to goal scoring zones (identified by AprilTags 20 and 24)
- Rejection of non-goal tags (Obelisk tags 21, 22, 23)
- Camera offset compensation for accurate flywheel-to-target alignment (3.5" left of center)
- Alliance flexibility without code changes between matches

---

## ✨ Features

### Vision System
- ✅ **Limelight 3A integration** - Industry-standard vision processor
- ✅ **AprilTag filtering** - Only targets your alliance's goal
- ✅ **Camera offset compensation** - Accounts for 3.5" left-of-center mounting
- ✅ **Proportional control** - Smooth acceleration/deceleration during alignment
- ✅ **Wrong tag detection** - Warns drivers when seeing opponent's goal
- ✅ **Comprehensive telemetry** - Real-time feedback to drivers

### Control System
- ✅ **Alliance selection** - Choose Blue/Red during INIT via gamepad
- ✅ **Smart control blending** - Maintains manual control during auto-align
- ✅ **Half-speed mode** - Fine positioning with right bumper
- ✅ **Power normalization** - Prevents power loss during diagonal strafing
- ✅ **Dual gamepad support** - Driver (gamepad1) and Operator (gamepad2)

### Reliability
- ✅ **Graceful fallbacks** - Full manual control if vision fails
- ✅ **Error handling** - Comprehensive try-catch and null checks
- ✅ **Status telemetry** - Real-time system diagnostics
- ✅ **Competition tested** - Battle-hardened code structure

---

## 🔧 Hardware Requirements

### Essential Components

| Component | Model/Type | Quantity | Configuration Name |
|-----------|------------|----------|-------------------|
| **Control Hub** | REV Control Hub | 1 | N/A |
| **Driver Hub** | REV Driver Hub | 1 | N/A |
| **Camera** | Limelight 3A | 1 | `Limelight` |
| **Drive Motors** | FTC-legal motors | 4 | `leftFrontDrive`, `rightFrontDrive`, `leftRearDrive`, `rightRearDrive` |
| **Launcher Motor** | DcMotorEx capable | 1 | `launcher` |
| **Intake Motor** | FTC-legal motor | 1 | `intake` |
| **Loader** | Continuous Rotation Servo | 1 | `loader` |
| **Lift Servo** | Standard Servo | 1 | `lift` |
| **Window Servos** | Standard Servo | 2 | `Window1`, `Window2` |

### Hardware Configuration

**Motor Directions:**
- Left motors: **REVERSE**
- Right motors: **FORWARD**

**Camera Mounting:**
- Position: **3.5 inches LEFT of flywheel** (when viewing from behind robot)
- Orientation: **Sideways** (USB-C port facing UP)
- Pipeline: **#8** (AprilTag detection)
- Configured offset: **+3.34°** (for 60-inch shooting distance)

---

## 💻 Software Requirements

### Development Environment

- **Android Studio** - Ladybug (2024.2) or newer
- **Java JDK** - Version 8 or 11
- **FTC SDK** - Version 9.0 or newer ⚠️ **Required for Limelight support**
- **Git** - For version control

### Robot Controller

- **FTC Robot Controller App** - Version 9.0+
- **Android OS** - 6.0 (Marshmallow) or newer
- **Limelight Firmware** - Latest version from limelightvision.io

⚠️ **Critical:** Limelight support was added in FTC SDK v9.0. Earlier versions will not compile.

---

## 📥 Installation

### Step 1: Open Project in Android Studio

This project is already set up in the FTC Robot Controller repository structure.

1. Launch **Android Studio**
2. Select **File → Open**
3. Navigate to this repository folder
4. Click **OK** and wait for Gradle sync

### Step 2: Verify Required Files

Ensure these **2 files** exist in TeamCode:

```
TeamCode/src/main/java/org/firstinspires/ftc/teamcode/
├── MecanumOpMode_COMPETITION_READY.java  ⭐ Main OpMode
└── TagFinder_WITH_TAG_FILTERING.java    ⭐ Vision system
```

### Step 3: Build Project

```bash
# In Android Studio
Build → Make Project
# Or press: Ctrl+F9 (Windows/Linux) / Cmd+F9 (Mac)
```

Wait for "BUILD SUCCESSFUL" message.

### Step 4: Deploy to Robot

1. Connect Robot Controller to computer via USB
2. Select **Run → Run 'TeamCode'** (green play button)
3. Select Robot Controller device
4. Wait for "Install successfully finished"

### Step 5: Configure Hardware (Driver Hub)

Go to: **Configure Robot → [Your Configuration Name]**

**Add/verify these devices with EXACT names:**

**Motors:**
```
leftFrontDrive    (DcMotor)          Direction: REVERSE
rightFrontDrive   (DcMotor)          Direction: FORWARD
leftRearDrive     (DcMotor)          Direction: REVERSE
rightRearDrive    (DcMotor)          Direction: FORWARD
launcher          (DcMotorEx)        Direction: REVERSE
intake            (DcMotor)          Direction: [Test to determine]
```

**Servos:**
```
loader    (CRServo)
lift      (Servo)
Window1   (Servo)
Window2   (Servo)
```

**Camera:**
```
Limelight (Limelight3A)
```

⚠️ **Device names are case-sensitive and must match exactly!**

### Step 6: Configure Limelight

1. Connect laptop to robot's WiFi network
2. Open browser: `http://limelight.local:5800`
   - If that doesn't work, find IP in Driver Hub → Configure → USB Devices
3. Go to **Settings** tab
4. Set **Camera Orientation**:
   - Try **90°** or **270°**
   - Choose the one that makes AprilTags appear **upright** (not sideways)
5. Verify **Pipeline 8** is selected (AprilTag detection)
6. Click **Save Settings**
7. Click **Reboot** and wait ~30 seconds

✅ **Verify:** Point camera at AprilTag - should see green box around tag in Limelight web view

---

## 🚀 Quick Start

### First-Time Setup (5 minutes)

1. **Power on** Robot Controller
2. **Connect** Driver Station
3. **Select** OpMode: `COMPETITION READY - AUTO SELECT ALLIANCE`
4. **Press INIT**
5. **Select alliance:**
   - **D-Pad UP** = Blue Alliance (targets Tag 20)
   - **D-Pad DOWN** = Red Alliance (targets Tag 24)
   - Press **A** or **B** to **confirm**
6. **Verify telemetry** shows correct alliance and target tag
7. **Press START**

### Driver Controls (Gamepad 1)

| Control | Function |
|---------|----------|
| **Left Stick Y** | Drive forward/backward |
| **Left Stick X** | Strafe left/right |
| **Right Stick X** | Rotate |
| **Right Bumper** | Half speed mode (hold) |
| **B Button** | Auto-align to goal (HOLD continuously) |
| **Left Bumper** | Open window servos |
| **A Button** | Close window servos |

### Operator Controls (Gamepad 2)

| Control | Function | Velocity |
|---------|----------|----------|
| **A Button** | Launcher - Close range | -1250 RPM |
| **Y Button** | Launcher - Far range | -1500 RPM |
| **B Button** | Launcher - Super close | -1000 RPM |
| **X Button** | Launcher OFF | 0 RPM |
| **D-Pad Left** | Intake ON | |
| **D-Pad Right** | Spit out (reverse) | |
| **D-Pad Up** | Lift up (hold) | |

### Auto-Alignment Procedure

1. Drive to shooting position **(5-6 feet from goal)**
2. **HOLD gamepad1 B button** (don't tap - hold continuously)
3. **Release all joysticks** for smoothest alignment
4. **Watch telemetry** for "ALIGNED: YES - READY TO SHOOT"
5. **Release B button**
6. **Press Y** on gamepad2 to spin up launcher
7. **Load and shoot**

---

## 📖 Usage

### Alliance Selection (During INIT Phase)

**No code changes needed between matches!**

```
During INIT (before pressing START):

1. Press D-Pad UP   → Selects Blue Alliance (Target: Tag 20)
2. Press D-Pad DOWN → Selects Red Alliance (Target: Tag 24)
3. Press A or B     → Confirms selection
4. Check telemetry  → Verify correct alliance displayed

Telemetry will show:
"Alliance: BLUE (Tag 20)" or "Alliance: RED (Tag 24)"
```

**To change selection:** Press STOP, INIT again, re-select alliance

### Auto-Alignment Behavior

The robot uses **smart control blending** during auto-alignment:

| Situation | Manual Control | Auto Correction | Purpose |
|-----------|----------------|-----------------|---------|
| **Aligned with correct tag** | 10% | 90% | Fine position hold, resist bumps |
| **Aligning to correct tag** | 30% | 70% | Active alignment with driver assist |
| **Wrong tag visible** | 100% | 0% | Full manual control (safety) |
| **No tag visible** | 100% | 0% | Full manual control |

**Best practice:** Release all joysticks when holding B button for smoothest alignment.

### Telemetry Display

**During auto-align, you'll see:**

```
Status: Run Time: 1:23
Alliance: BLUE (Tag 20)
Mode: AUTO-ALIGN

AprilTag: CORRECT TAG - ID 20
TX Raw (camera): 2.5 deg
TX Compensated: 5.84 deg
Camera Offset: 3.34 deg
TY (vertical): -1.2 deg
TA (area): 3.45%
Strafe Correction: -0.117
Forward Correction: 0.018
ALIGNED: NO

Detected Tag: 20
```

**When aligned:**
```
ALIGNED: YES - READY TO SHOOT
```

### Error Messages

| Message | Meaning | Action |
|---------|---------|--------|
| **"Limelight: FAILED TO INITIALIZE"** | Camera not detected | Check USB connection |
| **"AprilTag: NO FIDUCIAL DETECTED"** | No tag visible | Point at goal |
| **"AprilTag: WRONG TAG DETECTED!"** | Seeing opponent's goal | Drive to correct goal |
| **">>> SEEING BLUE GOAL <<<"** | Detected Tag 20 | OK if Blue alliance |
| **">>> SEEING RED GOAL <<<"** | Detected Tag 24 | OK if Red alliance |
| **">>> SEEING OBELISK TAG <<<"** | Detected Tag 21/22/23 | Move to see goal tags |
| **"NO TARGET"** | No AprilTag found | Adjust position/lighting |

---

## 📁 File Structure

```
FtcRobotController_limelight/
├── TeamCode/
│   └── src/main/java/org/firstinspires/ftc/teamcode/
│       ├── MecanumOpMode_COMPETITION_READY.java  ⭐ REQUIRED - Main TeleOp
│       ├── TagFinder_WITH_TAG_FILTERING.java    ⭐ REQUIRED - Vision system
│       │
│       ├── MecanumOpMode.java                    (Alternative - basic version)
│       ├── MecanumOpMode_COMPETITION_APRILTAG.java (Alternative)
│       ├── MecanumOpMode_WITH_TAG_FILTERING.java   (Alternative)
│       │
│       ├── TagFinder.java                        (Legacy - broken)
│       ├── TagFinder_FIXED.java                  (Legacy - superseded)
│       │
│       ├── GoBildaPinpointDriver.java            (Optional - odometry)
│       ├── PinPoint_Execution.java               (Optional - autonomous)
│       └── Camera_Code.java                      (Reference only)
│
├── DEPLOYMENT_GUIDE.md    ⭐ Comprehensive setup & troubleshooting (890 lines)
├── TEAM_README.md         ⭐ This file - Project documentation
├── README.md              (Original FTC SDK README)
└── build.gradle           (FTC SDK configuration)

⭐ = Essential files for competition
```

### Core Files (Required)

**MecanumOpMode_COMPETITION_READY.java** (404 lines)
- Main TeleOp program
- Dual gamepad controls (driver + operator)
- Alliance selection system during INIT
- Vision system integration
- Mecanum drive calculations
- Motor and servo control logic

**TagFinder_WITH_TAG_FILTERING.java** (299 lines)
- Limelight camera interface
- AprilTag detection and filtering by ID
- Proportional control for smooth alignment
- Camera offset compensation (+3.34° for 3.5" left mounting)
- Wrong tag rejection and warnings
- Comprehensive telemetry output

### Optional Files

**GoBildaPinpointDriver.java** - Odometry driver for goBILDA Pinpoint Computer (not currently used)

**PinPoint_Execution.java** - Autonomous movement controller with PD control (prepared but not integrated)

### Legacy/Alternative Files

**Other OpMode variants** - Development iterations, kept for reference or as fallback options

---

## ⚙️ Configuration

### Camera Offset Tuning

If flywheel doesn't center on target during auto-align:

**File:** `TagFinder_WITH_TAG_FILTERING.java` (line 56)

```java
public static double CAMERA_OFFSET_TX_DEGREES = 3.34;  // Current setting

// Shooting distance adjustments:
// 48 inches (close):  4.17°
// 60 inches (medium): 3.34° ← default
// 72 inches (far):    2.78°

// Formula: offset = atan(3.5 / shooting_distance_inches) × 57.3
```

**Testing procedure:**
1. Position robot at typical shooting distance (60 inches)
2. Center **camera** (not flywheel) on AprilTag
3. Activate auto-align with B button
4. Observe if **flywheel** centers on target
5. If flywheel is left of target: Increase offset (try 4.0)
6. If flywheel is right of target: Decrease offset (try 2.5)
7. If way off (wrong direction): Change sign to -3.34
8. Rebuild and test again

### Auto-Alignment Speed

If alignment is too slow, too fast, or oscillates:

**File:** `TagFinder_WITH_TAG_FILTERING.java` (lines 31-40)

```java
// Proportional gains
public static double kP_STRAFE = 0.02;   // Horizontal alignment speed
public static double kP_FORWARD = 0.015; // Forward/back adjustment speed

// Maximum correction power (safety limit)
public static double MAX_CORRECTION_POWER = 0.3;  // Range: 0.0 to 1.0

// Tuning guide:
// - Too slow/sluggish: Increase kP values (try 0.03, 0.02)
// - Too fast/jerky: Decrease kP values (try 0.015, 0.01)
// - Oscillates back and forth: Decrease kP values significantly
// - Doesn't move at all: Increase MAX_CORRECTION_POWER (try 0.5)
```

### Drive Speed Adjustment

To change default drive speed:

**File:** `MecanumOpMode_COMPETITION_READY.java` (line 174)

```java
double speedMultiplier = gamepad1.right_bumper ? 0.5 : 1.0;

// Adjust second value for different full-speed setting:
// 0.7 = 70% speed (recommended for beginners)
// 0.8 = 80% speed
// 1.0 = 100% speed (current default)
```

### Launcher Velocities

To adjust launcher speeds for different shooting distances:

**File:** `MecanumOpMode_COMPETITION_READY.java` (lines 275-280)

```java
if (launchPowerClose) {
    Launcher.setVelocity(-1250);  // Close range (gamepad2 A)
} else if (launchPowerFar) {
    Launcher.setVelocity(-1500);  // Far range (gamepad2 Y)
} else if (launchPowerSuperClose) {
    Launcher.setVelocity(-1000);  // Super close (gamepad2 B)
}

// Adjustments:
// - Higher absolute value = faster spin
// - Keep negative sign (motor direction)
// - Test incrementally (adjust by 100-200 at a time)
```

### Servo Positions

To adjust window servo positions:

**File:** `MecanumOpMode_COMPETITION_READY.java` (lines 265-270)

```java
// Window open
window_opener_1.setPosition(1.0);  // Range: 0.0 to 1.0
window_opener_2.setPosition(1.0);

// Window close
window_opener_1.setPosition(0.3);
window_opener_2.setPosition(0.3);

// Adjust values based on your servo orientation
// Test incrementally (change by 0.1 at a time)
```

---

## 🔍 Troubleshooting

### Quick Diagnostics

| Symptom | Most Likely Cause | Quick Fix |
|---------|------------------|-----------|
| **Camera shows 0.00, 0.00, 0.00** | Limelight not connected/initialized | Check USB cable, reboot Robot Controller |
| **Robot turns when pushing forward** | Motor directions wrong | Check config: left=REVERSE, right=FORWARD |
| **Auto-align doesn't move** | Camera corrections too weak | Increase MAX_CORRECTION_POWER to 0.5 |
| **Targets wrong goal** | Alliance not selected | Verify alliance during INIT phase |
| **OpMode not in menu** | Build failed or @Disabled | Check build output, remove @Disabled annotation |
| **Camera image sideways** | Orientation not configured | Set Limelight orientation to 90° or 270° |

### Detailed Troubleshooting

**For comprehensive troubleshooting with 30+ scenarios, see:**
👉 **[DEPLOYMENT_GUIDE.md](DEPLOYMENT_GUIDE.md)** - 890-line guide covering:
- Camera/Limelight issues (8 problems)
- Drive control issues (5 problems)
- Mechanism issues (5 problems)
- Alliance selection issues
- Android Studio build errors
- Competition day emergencies

### Common Issues - Quick Solutions

#### Problem: Camera shows "0.00, 0.00, 0.00, 0.00"

**Cause:** Limelight not communicating with Robot Controller

**Solution:**
1. Check Limelight LED - should be solid green
2. Check USB cable firmly connected at both ends
3. Driver Hub → Configure → USB Devices - verify "Limelight" device present
4. Reboot Robot Controller
5. If still failing: Check Limelight web interface at limelight.local:5800

#### Problem: Camera image is sideways

**Solution:**
1. Go to `http://limelight.local:5800`
2. Click **Settings** tab
3. Find **Camera Orientation** setting
4. Point camera at AprilTag
5. Try **90°** - if tag appears upright, save and reboot
6. Try **270°** - if tag appears upright, save and reboot
7. Verify tag remains upright after reboot

#### Problem: Auto-align centers camera instead of flywheel

**Cause:** Camera offset has wrong sign

**Solution:**
1. Open `TagFinder_WITH_TAG_FILTERING.java`
2. Find line 56: `CAMERA_OFFSET_TX_DEGREES = 3.34`
3. Change to: `CAMERA_OFFSET_TX_DEGREES = -3.34`
4. Build → Make Project
5. Deploy and test again

#### Problem: Robot drifts during auto-align

**This is normal behavior!**
- 10-30% manual control remains during alignment (intentional design)
- Helps resist field bumps and allows driver corrections
- For smoothest alignment: Release all joysticks completely

#### Problem: "WRONG TAG DETECTED!" warning

**Cause:** Camera sees opponent's goal or obelisk tag

**Solutions:**
- **Check alliance selection:** Verify correct alliance during INIT
- **Drive to correct goal:** Reposition robot to see your alliance's goal
- **If seeing obelisk (21/22/23):** Move robot to see goal tags (20 or 24)

---

## 📚 Additional Resources

### Documentation

- **[DEPLOYMENT_GUIDE.md](DEPLOYMENT_GUIDE.md)** - 890-line comprehensive setup, testing, and troubleshooting guide
- **[FTC Game Manual](https://www.firstinspires.org/resource-library/ftc/game-and-season-info)** - Official rules and regulations
- **[Limelight Documentation](https://docs.limelightvision.io/)** - Camera configuration and API reference
- **[FTC Programming Guide](https://ftc-docs.firstinspires.org/)** - Official FTC programming tutorials

### Learning Resources

- **FTC SDK Javadoc:** [javadoc.io/doc/org.firstinspires.ftc](https://javadoc.io/doc/org.firstinspires.ftc)
- **Limelight Tutorials:** [docs.limelightvision.io/tutorials](https://docs.limelightvision.io/)
- **Mecanum Drive Math:** Search "mecanum drive kinematics" on YouTube
- **Java Programming:** [docs.oracle.com/javase/tutorial](https://docs.oracle.com/javase/tutorial/)

### Community Support

- **FTC Discord:** [discord.gg/first-tech-challenge](https://discord.gg/first-tech-challenge)
- **FTC Forums:** [ftcforum.firstinspires.org](https://ftcforum.firstinspires.org/)
- **r/FTC Reddit:** [reddit.com/r/FTC](https://reddit.com/r/FTC)
- **Chief Delphi FTC:** [chiefdelphi.com](https://chiefdelphi.com/)

---

## 👥 Team Information

### Development Team

- **Lead Programmer:** [Your Name]
- **Vision Systems:** [Team Member]
- **Driver Interface:** [Team Member]
- **Testing & QA:** [Team Member]

### Team Details

- **Team Number:** [Your FTC Team Number]
- **Team Name:** [Your Team Name]
- **Region:** [Your Region/League]
- **Season:** 2024-2025 (DECODE)

### Contact

- **Email:** [team@email.com]
- **GitHub:** [github.com/your-team]
- **Website:** [yourteam.com]

---

## 🏁 Pre-Competition Checklist

### Hardware ✓
- [ ] All motor cables secure and labeled
- [ ] Limelight USB cable firmly connected
- [ ] Camera lens clean (no smudges)
- [ ] Limelight LED shows solid green
- [ ] Battery fully charged (12.5V+ no load)
- [ ] All servos move smoothly
- [ ] Wheels spin freely

### Software ✓
- [ ] Latest code deployed to Robot Controller
- [ ] OpMode appears in Driver Station menu
- [ ] Build successful (no errors)
- [ ] Backup copy saved to USB drive
- [ ] Limelight orientation configured (image upright)
- [ ] Limelight Pipeline 8 selected
- [ ] Camera offset set to 3.34° in code
- [ ] All hardware device names match code

### Testing ✓
- [ ] Drive controls work (all 6 directions)
- [ ] Half-speed mode works
- [ ] Auto-align works from multiple positions
- [ ] Both alliances tested (Blue/Red)
- [ ] Alliance selection works during INIT
- [ ] Launcher spins at all 3 speeds
- [ ] Intake and loader work
- [ ] Window servos open/close correctly
- [ ] Telemetry shows real values (not 0.00)

### Team Readiness ✓
- [ ] Drivers practiced with code (2+ hours)
- [ ] Alliance selection practiced 20+ times
- [ ] Auto-align practiced from various positions
- [ ] Manual driving practiced (backup plan)
- [ ] Emergency restart procedure timed
- [ ] Pre-match routine established
- [ ] Communication signals agreed upon

### Competition Bag ✓
- [ ] Laptop with Android Studio
- [ ] USB cable (Robot Controller)
- [ ] Spare gamepad batteries
- [ ] Spare robot battery (charged)
- [ ] Basic tools (screwdrivers, zip ties, tape)
- [ ] Deployment guide (printed)
- [ ] Notebook for tracking issues
- [ ] USB drive with code backup

---

## 🚀 Match Day Procedure

### 10 Minutes Before Match:
1. Check battery fully charged and connected
2. Verify all motor cables secure
3. Confirm Limelight LED is green
4. Power on Robot Controller
5. Connect Driver Station

### 5 Minutes Before (Queuing):
1. Load OpMode: "COMPETITION READY - AUTO SELECT ALLIANCE"
2. Press **INIT**
3. **Select alliance** (D-Pad UP for Blue, DOWN for Red)
4. Press **A** or **B** to **confirm**
5. **Verify telemetry** shows correct target tag ID
6. Test joysticks for response

### On Field (Before START):
1. Place robot in starting position
2. Drivers ready with gamepads
3. **Confirm alliance one last time** (check telemetry)
4. Deep breath - you've got this!
5. Press **START** when referee signals

### During Match:
1. Drive to shooting position
2. **HOLD B button** for auto-align
3. Watch for "ALIGNED: YES" on telemetry
4. Release B, spin up launcher, shoot
5. If Limelight fails: switch to manual driving

### After Match:
1. Note any issues in notebook
2. Check telemetry log for errors
3. Troubleshoot immediately if problems occurred
4. Recharge battery
5. Prepare for next match

---

## 📊 Project Statistics

- **Core Code:** ~700 lines (2 essential files)
- **Documentation:** 890+ lines (deployment guide)
- **FTC SDK Version:** 11.0
- **Development Start:** [Date]
- **Competition Ready:** December 2024
- **Status:** ✅ Production Ready

---

## 📄 License

This project is licensed under the **BSD 3-Clause License** - same as the FTC SDK.

```
Copyright (c) 2024, [Your FTC Team Name]
All rights reserved.

Redistribution and use in source and binary forms, with or without
modification, are permitted provided that the conditions in the
BSD 3-Clause License are met.
```

See the FTC SDK README.md for full license text.

---

## 🙏 Acknowledgments

### Organizations
- **FIRST** - For organizing FIRST Tech Challenge
- **Qualcomm** - For providing the Robot Controller platform
- **REV Robotics** - For Control Hub hardware
- **Limelight Vision** - For the Limelight 3A camera system

### Community
- FTC teams who shared knowledge and resources
- FTC Discord community for support
- Mentors and coaches for guidance
- Parents and sponsors for support

---

## 📞 Support & Contact

### Getting Help

1. **Check documentation:**
   - TEAM_README.md (this file)
   - DEPLOYMENT_GUIDE.md (comprehensive troubleshooting)
   - Original FTC SDK README.md

2. **Community resources:**
   - FTC Discord: discord.gg/first-tech-challenge
   - FTC Forums: ftcforum.firstinspires.org
   - r/FTC subreddit

3. **Technical support:**
   - Limelight: limelightvision.io/pages/contact-us
   - FTC: ftcsupport@firstinspires.org

---

<div align="center">

**Built for the FIRST Tech Challenge DECODE (2024-2025) Season**

⭐ **Good luck at competition!** ⭐

[View Deployment Guide](DEPLOYMENT_GUIDE.md) · [FTC Documentation](https://ftc-docs.firstinspires.org/) · [Limelight Docs](https://docs.limelightvision.io/)

---

**© 2024-2025 [Your FTC Team Name] | FTC Team #[Your Team Number]**

*FIRST® and FIRST® Tech Challenge are registered trademarks of For Inspiration and Recognition of Science and Technology (FIRST).*

</div>
