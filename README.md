# FTC Limelight Competition Code Package

**Essential files for FTC Robot with Limelight 3A vision system**

---

## 📦 What's Included

This package contains only the **essential files** needed to deploy and operate the Limelight vision-based TeleOp system for FTC competition.

### Files in This Package:

```
limelight-ops/
├── TEAM_README.md                    ⭐ Project documentation
├── DEPLOYMENT_GUIDE.md               ⭐ Setup & troubleshooting guide
└── TeamCode/
    └── src/main/java/org/firstinspires/ftc/teamcode/
        ├── MecanumOpMode_COMPETITION_READY.java    ⭐ Main TeleOp program
        └── TagFinder_WITH_TAG_FILTERING.java       ⭐ Vision system
```

⭐ = All files are essential for competition

---

## 🚀 Quick Deploy

### Step 1: Copy to Your FTC Project

1. Open your **FTC Robot Controller** project in Android Studio
2. Copy these 2 Java files to your TeamCode folder:
   ```
   From: limelight-ops/TeamCode/src/main/java/org/firstinspires/ftc/teamcode/
   To:   YourProject/TeamCode/src/main/java/org/firstinspires/ftc/teamcode/

   Files to copy:
   - MecanumOpMode_COMPETITION_READY.java
   - TagFinder_WITH_TAG_FILTERING.java
   ```

### Step 2: Build and Deploy

1. In Android Studio: **Build → Make Project**
2. Connect Robot Controller via USB
3. **Run → Run 'TeamCode'**
4. Wait for "Install successfully finished"

### Step 3: Configure Hardware

See **DEPLOYMENT_GUIDE.md** Part 3 for detailed hardware configuration.

### Step 4: Configure Limelight

See **DEPLOYMENT_GUIDE.md** Part 2 for Limelight camera setup.

---

## 📚 Documentation

### Start Here:
1. **[TEAM_README.md](TEAM_README.md)** - Complete project documentation
   - Features overview
   - Hardware/software requirements
   - Installation instructions
   - Usage guide
   - Configuration options

2. **[DEPLOYMENT_GUIDE.md](DEPLOYMENT_GUIDE.md)** - Comprehensive troubleshooting
   - Step-by-step setup (Parts 1-4)
   - Pre-competition testing (Part 5)
   - 30+ troubleshooting scenarios
   - Competition day procedures
   - Emergency procedures

### Quick Reference:
- **Required FTC SDK Version:** 9.0 or newer (for Limelight support)
- **Camera:** Limelight 3A
- **Drive System:** Mecanum 4-wheel
- **OpMode Name:** "COMPETITION READY - AUTO SELECT ALLIANCE"

---

## ⚠️ Important Notes

### Before You Deploy:

1. **Check FTC SDK Version**
   - Must be version 9.0 or newer
   - Limelight support added in v9.0
   - Earlier versions will NOT compile

2. **Hardware Configuration Names**
   - Device names in Robot Controller config must match EXACTLY:
     - Motors: `leftFrontDrive`, `rightFrontDrive`, `leftRearDrive`, `rightRearDrive`
     - Launcher: `launcher` (DcMotorEx)
     - Intake: `intake`
     - Servos: `loader`, `lift`, `Window1`, `Window2`
     - Camera: `Limelight` (Limelight3A)

3. **Camera Mounting**
   - Mounted 3.5 inches LEFT of flywheel center
   - Orientation: Sideways (USB-C port UP)
   - Must configure rotation in Limelight web interface

4. **Alliance Selection**
   - MUST select alliance during INIT phase (before START)
   - D-Pad UP = Blue (Tag 20)
   - D-Pad DOWN = Red (Tag 24)
   - Press A or B to confirm

---

## 🎮 Controls Quick Reference

### Gamepad 1 (Driver):
- Left Stick: Drive forward/back, strafe left/right
- Right Stick X: Rotate
- Right Bumper: Half speed mode
- **B Button (HOLD): Auto-align to goal**
- Left Bumper: Open window servos
- A: Close window servos

### Gamepad 2 (Operator):
- A: Launcher close range
- Y: Launcher far range
- B: Launcher super close
- X: Launcher OFF
- D-Pad Left: Intake
- D-Pad Right: Spit out
- D-Pad Up: Lift

---

## 🔧 Common Issues

| Problem | Solution |
|---------|----------|
| Camera shows 0.00, 0.00 | Check USB connection, reboot Robot Controller |
| Wrong drive direction | Check motor directions (left=REVERSE, right=FORWARD) |
| OpMode not in menu | Verify build successful, no @Disabled annotation |
| Camera image sideways | Configure orientation at limelight.local:5800 |

**For detailed troubleshooting, see DEPLOYMENT_GUIDE.md**

---

## 📞 Support

### Documentation:
- **TEAM_README.md** - Project overview and usage
- **DEPLOYMENT_GUIDE.md** - Complete setup and troubleshooting

### FTC Resources:
- **FTC Forums:** ftcforum.firstinspires.org
- **FTC Discord:** discord.gg/first-tech-challenge
- **FTC Docs:** ftc-docs.firstinspires.org

### Limelight Resources:
- **Limelight Docs:** docs.limelightvision.io
- **Limelight Support:** limelightvision.io/pages/contact-us

---

## ✅ Pre-Deployment Checklist

Before using at competition:

- [ ] FTC SDK version 9.0 or newer installed
- [ ] Both Java files copied to TeamCode folder
- [ ] Project builds without errors
- [ ] All hardware devices configured with correct names
- [ ] Limelight orientation configured (image upright)
- [ ] Limelight Pipeline 8 selected (AprilTag detection)
- [ ] Tested drive controls (all 6 directions)
- [ ] Tested auto-alignment with AprilTag
- [ ] Tested both Blue and Red alliance modes
- [ ] Read DEPLOYMENT_GUIDE.md completely

---

## 📄 File Information

- **Package Created:** December 23, 2024
- **FTC SDK Version:** 11.0
- **Season:** 2024-2025 DECODE
- **Total Files:** 4 (2 documentation, 2 code)
- **Total Size:** ~56 KB
- **Status:** Production Ready ✅

---

## 🎯 Next Steps

1. **Read TEAM_README.md** for complete project overview
2. **Follow DEPLOYMENT_GUIDE.md** for step-by-step setup
3. **Copy Java files** to your FTC project
4. **Configure hardware** on Driver Hub
5. **Configure Limelight** at limelight.local:5800
6. **Test thoroughly** before competition
7. **Practice alliance selection** 20+ times

---

<div align="center">

**Essential Competition Code Package**

Built for FTC 2024-2025 DECODE Season

[View Team README](TEAM_README.md) · [View Deployment Guide](DEPLOYMENT_GUIDE.md)

</div>
