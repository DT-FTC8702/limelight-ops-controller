# FTC Robot Competition Deployment Guide
**Quick Start Guide for TeleOp with Limelight Auto-Alignment**

---

## PART 1: Deploy Code to Robot (15 minutes)

### Step 1: Copy Files to Android Studio
1. Open **Android Studio** on your computer
2. Navigate to: `TeamCode/src/main/java/org/firstinspires/ftc/teamcode/`
3. Copy these **2 files** into that folder:
   - `MecanumOpMode_COMPETITION_READY.java`
   - `TagFinder_WITH_TAG_FILTERING.java`

### Step 2: Build and Deploy
1. In Android Studio, click **Build → Make Project** (or press Ctrl+F9 / Cmd+F9)
2. Wait for build to complete (check bottom status bar - should say "BUILD SUCCESSFUL")
3. Connect Robot Controller phone to computer via USB
4. Click **Run → Run 'TeamCode'** (green play button)
5. Select your **Robot Controller** device when prompted
6. Wait for "Install successfully finished" message

### Step 3: Verify Deployment
1. On the **Driver Station** phone, go to the OpMode menu
2. Look for: **"COMPETITION READY - AUTO SELECT ALLIANCE"**
3. ✅ If you see it, deployment succeeded!

---

## PART 2: Configure Limelight Camera (10 minutes)

### Step 1: Connect to Limelight
1. Make sure Robot Controller is **powered ON**
2. Connect your laptop to the **Robot's WiFi network**
3. Open a web browser (Chrome recommended)
4. Go to: **http://limelight.local:5800**
   - If that doesn't work, find Limelight IP in Robot Controller → Configure → USB Devices
   - Use: `http://[IP_ADDRESS]:5800`

### Step 2: Fix Sideways Camera Image
**Your camera is mounted sideways (USB-C port facing UP). We need to rotate the image.**

1. Click the **"Settings"** tab (gear icon ⚙️)
2. Scroll down to find **"Orientation"** or **"Camera Rotation"** setting
3. Point robot at an AprilTag
4. Try each rotation option until the AprilTag appears **UPRIGHT** (not sideways):
   - Try: **90°** or **"90° CW"** or **"Portrait"**
   - Try: **270°** or **"90° CCW"** or **"Portrait Flipped"**
5. When AprilTag looks upright, click **"Save Settings"**
6. Click **"Reboot"** button (or power cycle the Robot Controller)
7. ✅ Verify: AprilTag still appears upright after reboot

### Step 3: Verify Pipeline
1. In Limelight web interface, check **pipeline number** at top
2. Should be set to **Pipeline 8** (AprilTag detection)
3. If not, click pipeline dropdown and select **8**
4. Point camera at AprilTag - you should see **green boxes** around detected tags

---

## PART 3: Robot Hardware Configuration (5 minutes)

### Verify Hardware Names
On the **Driver Hub**, go to: Configure Robot → Select Configuration

**Check these device names match EXACTLY:**

**Motors:**
- `leftFrontDrive` (DcMotor)
- `rightFrontDrive` (DcMotor)
- `leftRearDrive` (DcMotor)
- `rightRearDrive` (DcMotor)
- `launcher` (DcMotorEx)
- `intake` (DcMotor)

**Servos:**
- `loader` (CRServo)
- `lift` (Servo)
- `Window1` (Servo)
- `Window2` (Servo)

**Camera:**
- `Limelight` (Limelight3A)

⚠️ **Spelling and capitalization must match exactly!**

---

## PART 4: Operating the Robot (Competition Day)

### Before Match Starts (INIT Phase):

1. Select OpMode: **"COMPETITION READY - AUTO SELECT ALLIANCE"**
2. Press **INIT** button
3. **SELECT YOUR ALLIANCE:**
   - Press **D-Pad UP** for **Blue Alliance** (targets Tag 20)
   - Press **D-Pad DOWN** for **Red Alliance** (targets Tag 24)
   - Press **A** or **B** to **CONFIRM**
4. Wait for "Ready to Start" message
5. Press **START** when match begins

### Driver Controls (Gamepad 1):

| Control | Action |
|---------|--------|
| **Left Stick Up/Down** | Move forward/backward |
| **Left Stick Left/Right** | Strafe left/right |
| **Right Stick Left/Right** | Rotate robot |
| **Right Bumper** | Half speed mode |
| **B Button (HOLD)** | Auto-align to goal AprilTag |
| **Left Bumper** | Open window servos |
| **A Button** | Close window servos |

### Operator Controls (Gamepad 2):

| Control | Action |
|---------|--------|
| **A Button** | Launcher - Close range |
| **Y Button** | Launcher - Far range |
| **B Button** | Launcher - Super close |
| **X Button** | Launcher OFF |
| **D-Pad Left** | Intake ON |
| **D-Pad Right** | Spit out |
| **D-Pad Up** | Lift up |

### Auto-Alignment Tips:
- Stand **5-6 feet** from goal AprilTag
- **HOLD gamepad1 B button** continuously
- Robot will automatically:
  - Strafe left/right to center
  - Move forward/back to optimal distance
  - Align **flywheel** (not camera) with target
- When telemetry shows **"ALIGNED: YES"**, release B and shoot
- If wrong tag detected, driver gets full manual control

---

## PART 5: Pre-Competition Testing (20 minutes)

### Test 1: Basic Drive Test
1. Initialize OpMode (select Blue or Red alliance)
2. Press START
3. Test each drive direction:
   - Left stick UP → Robot moves forward ✓
   - Left stick DOWN → Robot moves backward ✓
   - Left stick LEFT → Robot strafes left ✓
   - Left stick RIGHT → Robot strafes right ✓
   - Right stick LEFT → Robot rotates left ✓
   - Right stick RIGHT → Robot rotates right ✓
4. Test half-speed mode (hold right bumper)

### Test 2: Mechanism Test
1. **Launcher:** Press A, Y, B, X on gamepad2 - listen for motor speed changes
2. **Intake:** Press D-Pad Left - intake should run inward
3. **Spit:** Press D-Pad Right - intake should reverse
4. **Lift:** Press D-Pad Up - servo should move
5. **Windows:** Press gamepad1 Left Bumper (open), then A (close)

### Test 3: Camera Detection Test
1. Place an AprilTag 5-6 feet in front of robot
2. Use correct tag for your alliance (Blue=20, Red=24)
3. Check telemetry on Driver Station:
   - Should show "AprilTag: CORRECT TAG - ID [number]"
   - Should show TX, TY values (NOT 0.00, 0.00)
4. If seeing wrong tag (opponent's goal), telemetry should warn you

### Test 4: Auto-Alignment Test
1. Position robot off-center from AprilTag (about 3 feet left or right)
2. **HOLD gamepad1 B button**
3. Robot should:
   - Automatically strafe toward center of tag ✓
   - Move forward/back to optimal distance ✓
   - Stop when aligned ✓
4. Telemetry should show "ALIGNED: YES - READY TO SHOOT"
5. Release B button - robot should stop

### Test 5: Alliance Selection Test
1. **Before pressing START:**
   - Press D-Pad UP → Telemetry shows "BLUE ALLIANCE"
   - Press D-Pad DOWN → Telemetry shows "RED ALLIANCE"
   - Press A to confirm
2. Verify correct tag ID appears (Blue=20, Red=24)
3. Restart OpMode and test switching alliances

---

## TROUBLESHOOTING - COMPREHENSIVE GUIDE

### 🔴 CRITICAL: Robot Not Moving At All

**Symptoms:** Motors don't respond to joystick input
**Possible Causes & Fixes:**

1. **OpMode not started**
   - Press INIT, then START on Driver Station
   - Check that OpMode is selected (not blank)

2. **Emergency Stop activated**
   - Check Driver Station for red STOP indicator
   - Press START button to resume

3. **Motors not configured**
   - Go to Driver Hub → Configure Robot
   - Verify all 4 drive motors are listed
   - Names must match: `leftFrontDrive`, `rightFrontDrive`, `leftRearDrive`, `rightRearDrive`

4. **Motor controllers disconnected**
   - Check all motor cables firmly connected
   - Check for red error lights on motor controllers
   - Power cycle the Robot Controller

5. **Code crashed**
   - Check Driver Station for error messages
   - Press STOP, then restart OpMode
   - If repeating, check Android Studio for build errors

---

### 📹 CAMERA / LIMELIGHT ISSUES

#### Problem: Camera shows 0.00, 0.00, 0.00, 0.00 on telemetry
**Diagnosis:** Limelight not communicating with Robot Controller

**Fix Steps:**
1. Check Limelight LED status:
   - **Solid Green** = Working correctly
   - **Blinking Green** = Starting up (wait 30 seconds)
   - **Red/Off** = Not powered or connection issue

2. Check USB connection:
   - Unplug and replug USB cable at both ends
   - Try different USB port on Control Hub
   - Check for damaged USB cable

3. Verify hardware configuration:
   - Driver Hub → Configure Robot
   - Should see device named **"Limelight"** (exact spelling)
   - Type should be **"Limelight3A"**
   - If missing: Scan for USB devices, add Limelight

4. Reboot sequence:
   - Stop OpMode
   - Reboot Robot Controller (takes 1 minute)
   - Reinitialize OpMode
   - Check telemetry again

5. Check Limelight web interface:
   - Go to limelight.local:5800
   - Verify you can see camera image
   - If no image: Limelight hardware problem

#### Problem: Camera sees AprilTag but telemetry shows "NO TARGET"
**Diagnosis:** Wrong pipeline or tag filtering issue

**Fix Steps:**
1. Check pipeline number:
   - Go to limelight.local:5800
   - Top of screen shows current pipeline
   - Must be **Pipeline 8** (AprilTag detection)
   - Switch to pipeline 8 if different

2. Verify AprilTag appears in camera:
   - Should see **green box** around detected tag
   - Tag ID number should appear
   - If no green box: Tag not detected, adjust lighting or distance

3. Check alliance selection:
   - Telemetry might say "WRONG TAG DETECTED"
   - Verify you selected correct alliance during INIT
   - Blue alliance must see Tag 20, Red must see Tag 24

#### Problem: Camera image is sideways
**Fix:** Configure orientation (see PART 2, Step 2)
- Go to limelight.local:5800 → Settings
- Set orientation to 90° or 270°
- Save and reboot

#### Problem: Can't access limelight.local:5800
**Fix Option 1 - Use IP Address:**
1. Driver Hub → Configure Robot → [Your Config]
2. Look for "Limelight" device, note IP address (e.g., 192.168.43.123)
3. In browser: `http://[that_IP]:5800`

**Fix Option 2 - Network Issues:**
1. Verify computer connected to robot's WiFi
2. Ping the Limelight: Open terminal/command prompt
   - Type: `ping limelight.local`
   - Should see responses (not "Request timeout")
3. If ping fails: USB connection problem, see above

#### Problem: Auto-align sees tag but doesn't move
**Diagnosis:** Camera corrections not being applied

**Fix Steps:**
1. Verify you're **HOLDING** gamepad1 B button (not just tapping)
2. Check telemetry - should say "Mode: AUTO-ALIGN"
3. If still not moving:
   - Motor powers may be too small
   - In Android Studio, open `TagFinder_WITH_TAG_FILTERING.java`
   - Find line: `public static double MAX_CORRECTION_POWER = 0.3;`
   - Change to: `public static double MAX_CORRECTION_POWER = 0.5;`
   - Rebuild and deploy

---

### 🎮 DRIVE CONTROL ISSUES

#### Problem: Robot turns when you push forward
**Diagnosis:** Motor directions incorrect or mecanum equations wrong

**Fix Steps:**
1. Check motor directions in hardware config:
   - `leftFrontDrive` = **REVERSE**
   - `leftRearDrive` = **REVERSE**
   - `rightFrontDrive` = **FORWARD**
   - `rightRearDrive` = **FORWARD**

2. If directions are correct but still wrong:
   - Motors might be wired backwards
   - Swap motor cables physically OR flip direction in config

#### Problem: Robot moves backward when pushing forward
**Fix:** All motor directions are inverted
- In hardware config, flip ALL 4 motor directions
- Or adjust in code (not recommended)

#### Problem: Robot strafes diagonally instead of sideways
**Diagnosis:** Mecanum wheels installed wrong or motor wiring swapped

**Fix:**
1. Check mecanum wheel orientation:
   - Wheels should form an "X" pattern when viewed from above
   - Each wheel's roller should angle toward center of robot

2. Check motor connections:
   - Verify each motor cable goes to correct motor controller
   - Use labels/tape to mark which motor is which

#### Problem: Robot is too fast / too slow
**Fix - Adjust speed:**
- **Too fast:** Hold gamepad1 right bumper for half-speed mode
- **Always too fast:**
  1. Open `MecanumOpMode_COMPETITION_READY.java`
  2. Find line: `double speedMultiplier = gamepad1.right_bumper ? 0.5 : 1.0;`
  3. Change `1.0` to `0.7` (70% speed)
  4. Rebuild and deploy

#### Problem: Robot drifts during auto-align
**Diagnosis:** This is normal - manual control blending at work

**Explanation:**
- When nearly aligned: 10% manual control remains (helps resist bumps)
- When far from aligned: 30% manual control allowed
- Release joysticks completely during auto-align for best results

---

### ⚙️ MECHANISM ISSUES

#### Problem: Launcher doesn't spin
**Diagnosis:** Motor not configured or power issue

**Fix Steps:**
1. Check hardware config:
   - Device named **"launcher"** (lowercase)
   - Type must be **DcMotorEx** (not regular DcMotor)

2. Test with gamepad2:
   - Press Y (far range) - should hear high-speed spin
   - Press X to turn off
   - If no sound: Motor disconnected or controller issue

3. Check motor controller:
   - LED should be green when active
   - Red LED = error or disconnection

#### Problem: Launcher runs at wrong speed
**Fix:** Adjust velocities in code
1. Open `MecanumOpMode_COMPETITION_READY.java`
2. Find launcher velocity lines (around line 275-280):
   ```java
   Launcher.setVelocity(-1250);  // Close range
   Launcher.setVelocity(-1500);  // Far range
   Launcher.setVelocity(-1000);  // Super close
   ```
3. Adjust numbers as needed (higher = faster)
4. Rebuild and deploy

#### Problem: Intake runs backward
**Fix:** Reverse motor direction
- Option 1: In hardware config, change `intake` motor direction
- Option 2: In code, change `-0.5` to `0.5` (lines 286-287)

#### Problem: Window servos move to wrong position
**Fix:** Adjust servo positions
1. Open `MecanumOpMode_COMPETITION_READY.java`
2. Find window servo lines (around 265-270):
   ```java
   window_opener_1.setPosition(1.0);   // Open position
   window_opener_2.setPosition(1.0);
   // ...
   window_opener_1.setPosition(0.3);   // Close position
   window_opener_2.setPosition(0.3);
   ```
3. Adjust values between 0.0 (one end) and 1.0 (other end)
4. Test each value incrementally

#### Problem: Lift servo doesn't move
**Fix Steps:**
1. Check hardware config: Device named **"lift"** exists
2. Verify servo cable connected to correct port
3. Test during OpMode:
   - Press gamepad2 D-Pad UP (should move to position 0)
   - Release (should move to position 1)
4. If no movement: Servo may be broken or unpowered

---

### 🏁 ALLIANCE SELECTION ISSUES

#### Problem: Can't change alliance during INIT
**Diagnosis:** Buttons not responding or already confirmed

**Fix:**
- Press D-Pad UP or DOWN repeatedly
- If no response: May have already confirmed (look for checkmark on telemetry)
- Restart OpMode to re-select alliance

#### Problem: Selected wrong alliance, already confirmed
**Fix:**
1. Press **STOP** on Driver Station
2. Press **INIT** again
3. Re-select correct alliance
4. Confirm with A or B button

#### Problem: Robot targets wrong goal (opponent's tag)
**Diagnosis:** Alliance selection didn't register

**Fix:**
1. Check telemetry during match - shows current alliance
2. If wrong: **STOP** match immediately
3. Restart OpMode, re-select alliance
4. Verify telemetry shows: "Target Tag ID: 20" (Blue) or "24" (Red)

---

### 💻 ANDROID STUDIO / BUILD ISSUES

#### Problem: Build fails with errors
**Common Error 1: "Cannot resolve symbol 'TagFinder_WITH_TAG_FILTERING'"**
- **Fix:** File not in correct folder
  - Verify file is in: `TeamCode/src/main/java/org/firstinspires/ftc/teamcode/`
  - File name must be exactly: `TagFinder_WITH_TAG_FILTERING.java`
  - Try: File → Invalidate Caches → Restart

**Common Error 2: "package com.qualcomm.hardware.limelightvision does not exist"**
- **Fix:** FTC SDK version too old
  - Update FTC SDK to version 9.0 or newer
  - Limelight support added in SDK v9.0
  - Download from: github.com/FIRST-Tech-Challenge/FtcRobotController

**Common Error 3: Syntax errors in code**
- **Fix:** Code was modified incorrectly
  - Revert to original working version
  - Re-copy files from backup
  - Check for missing brackets `}` or semicolons `;`

#### Problem: Code deploys but OpMode doesn't appear
**Fix Steps:**
1. Check for `@Disabled` annotation:
   - Open `MecanumOpMode_COMPETITION_READY.java`
   - Look for line: `//@Disabled` or `@Disabled`
   - If present, delete that line or add `//` in front

2. Verify @TeleOp annotation exists:
   - Should see: `@TeleOp(name="COMPETITION READY - AUTO SELECT ALLIANCE", group="TeleOp")`
   - If missing, OpMode won't appear in menu

3. Check build output:
   - In Android Studio: View → Tool Windows → Build
   - Should say "BUILD SUCCESSFUL"
   - If errors, read error messages and fix

4. Clear app data on Robot Controller:
   - On Robot Controller phone: Settings → Apps → FTC Robot Controller
   - Press "Clear Data" and "Clear Cache"
   - Re-deploy code

#### Problem: Changes to code don't take effect
**Fix:** Old version still deployed
1. Build → Clean Project
2. Build → Rebuild Project
3. Run → Run 'TeamCode' (green play button)
4. Wait for "Install successfully finished"
5. Restart OpMode on Driver Station

---

### 🔋 COMPETITION DAY ISSUES

#### Problem: Code worked at home, not working at competition
**Common Causes:**

1. **Different lighting conditions**
   - Bright sunlight interferes with Limelight
   - **Fix:** Shield camera from direct light, adjust exposure in Limelight settings

2. **Different AprilTag size**
   - Practice tags vs. official tags may differ
   - **Fix:** Adjust camera distance or kP gains if needed

3. **Interference from other robots**
   - Multiple Limelights can interfere
   - **Fix:** Ensure each robot has unique name in Limelight settings

4. **Forgot to select alliance**
   - Easy to forget during competition stress
   - **Fix:** Add to pre-match checklist, driver must confirm alliance

#### Emergency: Robot not responding during match
**Quick Fixes:**
1. **STOP and restart** OpMode (costs 5-10 seconds but usually works)
2. **Disable auto-align:** Don't press B button, drive manually only
3. **Reboot Robot Controller** (costs 30+ seconds, last resort)

#### Match Strategy: If Limelight fails completely
**Backup Plan:**
- Switch to manual aiming
- Use driver skill instead of auto-align
- All other controls still work normally
- Practice manual shooting beforehand!

---

## PART 6: PERFORMANCE TUNING (Optional)

### Tuning Auto-Alignment Speed
If auto-alignment is too slow or too fast:

1. Open `TagFinder_WITH_TAG_FILTERING.java`
2. Find these lines (around line 31-34):
   ```java
   public static double kP_STRAFE = 0.02;   // Horizontal speed
   public static double kP_FORWARD = 0.015; // Vertical speed
   ```
3. Adjust values:
   - **Too slow:** Increase values (try 0.03 and 0.02)
   - **Too fast/jerky:** Decrease values (try 0.015 and 0.01)
   - **Oscillates back and forth:** Decrease values
4. Rebuild and test

### Tuning Camera Offset
If auto-alignment centers camera instead of flywheel:

1. Open `TagFinder_WITH_TAG_FILTERING.java`
2. Find line: `public static double CAMERA_OFFSET_TX_DEGREES = 3.34;`
3. Adjust:
   - **Flywheel left of target:** Increase value (try 4.0 or 4.5)
   - **Flywheel right of target:** Decrease value (try 2.5 or 2.0)
   - **Way off:** Wrong sign, change to -3.34
4. Rebuild and test from 60 inches away

### Tuning Different Shooting Distances
The offset changes based on distance:

| Your Shooting Distance | Set Offset To |
|------------------------|---------------|
| 48 inches (close) | 4.17° |
| 60 inches (medium) | 3.34° ← **default** |
| 72 inches (far) | 2.78° |

Formula: `offset = atan(3.5 / distance_in_inches) × 57.3`

---

## EMERGENCY PROCEDURES

### During Match: Code Crashes
1. **STOP** OpMode immediately (Driver Station)
2. **INIT** and **START** again (10 seconds)
3. Re-select alliance if needed
4. Continue match with manual controls if crash repeats

### Between Matches: Quick Fixes
**5-Minute Window:**
- ✅ Restart OpMode (fixes 80% of issues)
- ✅ Reboot Robot Controller (fixes 90% of issues)
- ✅ Check USB cables
- ✅ Check battery voltage (low battery = weird behavior)
- ❌ Don't try to modify code
- ❌ Don't reconfigure hardware unless certain

### Critical Failure: Switch to Backup OpMode
If COMPETITION_READY completely broken:

1. Use `MecanumOpMode.java` (basic version, no alliance selection)
2. Drives normally, B button for auto-align
3. No tag filtering (may target wrong goal - be careful!)

---

## WHAT TO BRING TO COMPETITION

### Mandatory Items
- [ ] Laptop with Android Studio installed
- [ ] USB cable for Robot Controller connection
- [ ] Backup copy of both Java files on USB drive
- [ ] This deployment guide (printed)
- [ ] Fully charged robot battery + backup battery
- [ ] Gamepad batteries (bring extras!)

### Highly Recommended
- [ ] USB WiFi adapter (to access Limelight if needed)
- [ ] Multimeter (check battery voltage)
- [ ] Spare USB cables
- [ ] Electrical tape and zip ties
- [ ] Small screwdriver set
- [ ] Notebook for tracking issues and settings

### Nice to Have
- [ ] External monitor (easier to see Driver Station)
- [ ] Phone with Limelight web interface access
- [ ] Backup phone with FTC apps installed
- [ ] Calibration AprilTag (print from FTC website)

---

## PRACTICE RECOMMENDATIONS

### Week Before Competition
1. **Practice alliance selection** - do it 20+ times until automatic
2. **Practice auto-align from various positions** - left, right, close, far
3. **Practice shooting sequence:**
   - Drive to position
   - Hold B to auto-align
   - Wait for "ALIGNED: YES"
   - Release B
   - Press Y to spin up launcher
   - Load and shoot
4. **Practice manual driving** - in case Limelight fails
5. **Practice switching alliances quickly** during INIT
6. **Time your restart procedure** - know how long reboot takes

### Day Before Competition
1. **Full system test** with everything connected
2. **Verify all hardware names** in configuration
3. **Test with actual AprilTags** (print from FTC website)
4. **Check Limelight firmware** is up to date
5. **Backup your code** to USB drive and cloud
6. **Charge all batteries** overnight

### At Competition (Before Matches)
1. **Test drive controls** in practice area
2. **Test auto-align** with field AprilTags
3. **Verify correct alliance tag targeting**
4. **Check battery voltage** before each match
5. **Run through pre-match checklist** (see below)

---

## PRE-MATCH CHECKLIST (Use Every Match!)

### 10 Minutes Before Match:
- [ ] Battery fully charged and connected
- [ ] All motor cables secure
- [ ] Limelight LED is green
- [ ] Robot Controller powered on
- [ ] Driver Station connected
- [ ] Gamepad batteries fresh

### 5 Minutes Before Match (Queuing):
- [ ] OpMode loaded: "COMPETITION READY - AUTO SELECT ALLIANCE"
- [ ] Press INIT
- [ ] Select correct alliance (Blue/Red)
- [ ] Confirm alliance selection
- [ ] Verify telemetry shows correct target tag ID
- [ ] Test joysticks - check response

### On Field (Before START):
- [ ] Robot placed in starting position
- [ ] Drivers ready with gamepads
- [ ] Confirm alliance one last time (check telemetry)
- [ ] Deep breath - you've got this!
- [ ] Press START when referee signals

### During Match:
- [ ] Drive to shooting position
- [ ] HOLD B button for auto-align
- [ ] Watch for "ALIGNED: YES" on telemetry
- [ ] Release B, spin up launcher, shoot
- [ ] If Limelight fails: switch to manual driving

### After Match:
- [ ] Note any issues in notebook
- [ ] Check telemetry log for errors
- [ ] If problems occurred: troubleshoot immediately
- [ ] Recharge battery
- [ ] Prepare for next match

---

## QUICK REFERENCE - CAMERA SETUP

**Camera Mounting:** 3.5 inches LEFT of flywheel, USB-C port UP
**Camera Offset:** +3.34° (compensates for off-center mounting)
**Pipeline:** #8 (AprilTag detection)
**Orientation:** 90° rotation (USB-C up)
**Target Tags:** Blue=20, Red=24

---

## BEFORE COMPETITION CHECKLIST

- [ ] Both Java files deployed to Robot Controller
- [ ] Build successful in Android Studio
- [ ] OpMode appears in Driver Station menu
- [ ] Limelight orientation configured (image upright)
- [ ] Limelight pipeline set to 8
- [ ] All hardware devices configured correctly
- [ ] Tested auto-alignment with AprilTag
- [ ] Verified correct alliance tag targeting
- [ ] Drivers practiced alliance selection during INIT
- [ ] Battery fully charged

---

## COMMON ERROR MESSAGES AND MEANINGS

| Error Message on Telemetry | What It Means | Quick Fix |
|----------------------------|---------------|-----------|
| "Limelight: FAILED TO INITIALIZE" | Limelight not detected via USB | Check USB connection, reboot Robot Controller |
| "AprilTag: NO FIDUCIAL DETECTED" | No AprilTag visible to camera | Point camera at tag, check pipeline #8 selected |
| "AprilTag: WRONG TAG DETECTED!" | Seeing opponent's goal or obelisk | Drive to correct goal, or verify alliance selection |
| ">>> SEEING BLUE GOAL <<<" | Camera sees Tag 20 (Blue goal) | Normal if Blue alliance, wrong if Red alliance |
| ">>> SEEING RED GOAL <<<" | Camera sees Tag 24 (Red goal) | Normal if Red alliance, wrong if Blue alliance |
| ">>> SEEING OBELISK TAG <<<" | Camera sees Tag 21, 22, or 23 | Move robot to see goal tags (20 or 24) |
| "NO TARGET" | No AprilTag detected at all | Aim camera at goal, check lighting conditions |
| "Mode: AUTO-ALIGN" | B button held, auto-alignment active | Normal during alignment |
| "Mode: MANUAL" | Manual driving mode | Normal when not aligning |
| "ALIGNED: YES - READY TO SHOOT" | Robot perfectly aligned with goal | Release B button, shoot! |

---

## TIPS FOR SUCCESS

### Driver Tips:
1. **Practice alliance selection** until you can do it blind
2. **Release ALL joysticks** when holding B for auto-align (smoother alignment)
3. **Use half-speed mode** (right bumper) for precise positioning
4. **Don't tap B** - HOLD it continuously during alignment
5. **Watch telemetry** for "ALIGNED: YES" before shooting
6. **If auto-align fails**, switch to manual immediately (don't waste time)

### Programming Tips:
1. **Always test after code changes** - don't assume it works
2. **Keep backup copy** of working code at all times
3. **Never modify code** at competition unless absolutely necessary
4. **Document all changes** - write down what you adjusted
5. **Test both alliances** before competition day

### Competition Day Tips:
1. **Arrive early** to test with field AprilTags (different lighting)
2. **Practice during practice matches** - use every opportunity
3. **Check battery voltage** before EVERY match (low battery = weird behavior)
4. **Have backup plan** ready if Limelight fails (manual shooting)
5. **Stay calm** - if code fails, restart OpMode and continue
6. **Communicate** - driver and operator must coordinate during auto-align

---

## QUICK START (TL;DR - Experienced Users)

**Deploy:**
1. Copy 2 files to TeamCode/teamcode folder
2. Build → Make Project → Run
3. Verify OpMode appears on Driver Station

**Configure:**
1. Go to limelight.local:5800 → Settings
2. Set orientation to 90° or 270° (AprilTag upright)
3. Verify Pipeline 8 selected
4. Save and reboot

**Test:**
1. INIT → Select alliance → Confirm
2. START → Test drive controls
3. Point at tag → HOLD B → Verify auto-align

**Match:**
1. INIT → D-Pad UP/DOWN → A to confirm
2. START → Drive to position
3. HOLD B → Wait for "ALIGNED: YES" → Shoot

---

## CONTACT & SUPPORT

### Where to Get Help:
- **FTC Forums:** ftcforum.firstinspires.org
- **FTC Discord:** discord.gg/first-tech-challenge
- **Limelight Support:** limelightvision.io/pages/contact-us
- **FTC GitHub:** github.com/FIRST-Tech-Challenge/FtcRobotController

### Useful Resources:
- **FTC Game Manual:** firstinspires.org/resource-library
- **AprilTag Images:** ftc-docs.firstinspires.org (official field tags)
- **Limelight Docs:** docs.limelightvision.io
- **FTC SDK Javadocs:** javadoc.io/doc/org.firstinspires.ftc

---

## FINAL PRE-COMPETITION CHECKLIST

**Print this section and check off before competition:**

### Hardware:
- [ ] All motor cables secure and labeled
- [ ] Limelight USB cable firmly connected
- [ ] Camera lens clean (no smudges or scratches)
- [ ] Limelight LED shows solid green when powered
- [ ] Battery fully charged (12.5V+ no load)
- [ ] All servos move smoothly (no binding)
- [ ] Wheels spin freely (no mechanical issues)
- [ ] Robot passes inspection (size, safety, etc.)

### Software:
- [ ] Latest code deployed to Robot Controller
- [ ] OpMode appears in Driver Station menu
- [ ] Build successful (no errors in Android Studio)
- [ ] Backup copy saved to USB drive and cloud
- [ ] Limelight orientation configured (image upright)
- [ ] Limelight Pipeline 8 selected
- [ ] Camera offset set to 3.34° in code
- [ ] All hardware device names match code

### Testing:
- [ ] Drive controls work correctly (all 6 directions)
- [ ] Half-speed mode works (right bumper)
- [ ] Auto-align works from multiple positions
- [ ] Both alliances tested (Blue Tag 20, Red Tag 24)
- [ ] Alliance selection works during INIT
- [ ] Launcher spins at all 3 speeds
- [ ] Intake and loader work correctly
- [ ] Window servos open and close properly
- [ ] Lift servo moves when commanded
- [ ] Telemetry shows correct values (not 0.00, 0.00)

### Team Readiness:
- [ ] Drivers practiced with this code (minimum 2 hours)
- [ ] Alliance selection practiced 20+ times
- [ ] Auto-align practiced from various positions
- [ ] Manual driving practiced (backup plan)
- [ ] Emergency restart procedure timed
- [ ] Pre-match routine established
- [ ] Communication signals agreed upon
- [ ] Backup OpMode identified (if COMPETITION_READY fails)

### Competition Bag:
- [ ] Laptop with Android Studio
- [ ] USB cable (Robot Controller connection)
- [ ] Spare gamepad batteries
- [ ] Spare robot battery (charged)
- [ ] Basic tools (screwdrivers, zip ties, tape)
- [ ] This deployment guide (printed)
- [ ] Notebook for tracking issues
- [ ] USB drive with code backup
- [ ] Phone chargers (for Driver Station/Robot Controller)

---

## YOU'RE READY! 🎉

If you've completed all the above steps:
✅ Your code is deployed correctly
✅ Your Limelight is configured properly
✅ Your robot is tested and ready
✅ Your team knows how to operate it

**Remember:**
- Stay calm during competition
- Restart OpMode if issues occur (fixes 80% of problems)
- Manual driving works even if Limelight fails
- Communication between driver and operator is key
- Have fun and good luck! 🤖

---

**Questions? Check telemetry on Driver Station for status messages and error details.**

**Last Updated:** 2025-12-23 | **Version:** Competition Ready v1.0 | **Pages:** Comprehensive Guide
