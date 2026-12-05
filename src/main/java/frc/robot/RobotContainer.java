// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

// To veiw the controller bindings there is a PadCrafter link here:
// https://www.padcrafter.com/?col=%23242424%2C%23606A6E%2C%23FFFFFF&outline=5.5&templates=Wrist%2FArm%2FHinge+Controller+Scheme%7CDriver+Controller+Scheme&plat=0&timestamp=1794953988299&leftStick=%7CSwerve%3A+Translation&rightStick=&dpadDown=&rightStickClick=Stow+Wrist%7CSwerve%3A+Rotation&dpadLeft=Level+1&dpadRight=Level+2&dpadUp=Level+3&xButton=Intake+Shell+Pos&yButton=Intake+Cell+Pos&leftTrigger=&rightTrigger=%7CSpin+End+Effector%28Speed%2FDirection+Based+of+Wrist+Pos%29&aButton=Dock+Angle&bButton=Shelf+Angle

package frc.robot;

import com.ctre.phoenix6.swerve.SwerveRequest;

import edu.wpi.first.wpilibj.smartdashboard.SendableChooser;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.subsytems.Arm;
import frc.robot.subsytems.swerve.CommandSwerveDrivetrain;
import frc.robot.redrocklib.logging.SmartDashboardNumber;
import frc.robot.subsytems.Autos;
import frc.robot.subsytems.EndEffector;

public class RobotContainer {
  private static Arm wrist = Arm.getInstance();
  private static EndEffector endEffector = EndEffector.getInstance();
  private static Autos autonomous = Autos.getInstance();
  private static CommandSwerveDrivetrain csd = CommandSwerveDrivetrain.getInstance();
  private SendableChooser<Command> chooser = new SendableChooser<>();
  private final SwerveRequest.FieldCentric csdRequest = new SwerveRequest.FieldCentric().withDeadband(0.1);

  private SmartDashboardNumber maxTranslationProportion = new SmartDashboardNumber("Swerve/Max Translation Proportion", 3);
  private SmartDashboardNumber maxRotationProportion = new SmartDashboardNumber("Swerve/Max Rotation Proportion", 2.6);
  private SmartDashboardNumber translationSlowRatio = new SmartDashboardNumber("Swerve/Translation Slow Ratio", 0.8);
  private SmartDashboardNumber rotationSlowRatio = new SmartDashboardNumber("Swerve/Rotation Slow Ratio", 0.6);

  private double activeRotationSlow = 1;
  private double activeTranslationSlow = 1;

  private WristState currentWristState;

  private enum WristState {
    STOW(wrist.stowAngleCommand(), endEffector.stopEndEffectorCommand(), "Stow"),
    // DOCK(wrist.outakeShellCommand(), endEffector.outakeL1Command()),
    SHELF(wrist.outakeNestedCommand(), endEffector.outakeShelfCommand(), "Shelf"),
    L1(wrist.outakeL1AngleCommand(), endEffector.outakeL1Command(), "Level One"),
    L2(wrist.outakeL2AngleCommand(), endEffector.outakeL2Command(), "Level Two"),
    L3(wrist.outakeL3AngleCommand(), endEffector.outakeL3Command(), "Level Three"),
    INTAKESHELL(wrist.intakeShellCommand(), endEffector.intakeCommand(), "Intake Shell"),
    INTAKECELL(wrist.intakeCellCommand(), endEffector.intakeCommand(), "Intake Cell");

    private Command wristPosCommand;
    private Command endEffectorCommand;

    private String posName;

    WristState(Command wristPositionCommand, Command endEffectorSpeedCommand, String name) {
      this.wristPosCommand = wristPositionCommand;
      this.endEffectorCommand = endEffectorSpeedCommand;
      this.posName = name;
    }

    public Command getAngleSetCommand() {
      return this.wristPosCommand;
    }

    public Command getEndEffectorCommand() {
      return this.endEffectorCommand;
    }

    public String getName() {
      return this.posName;
    }
  }

  private CommandXboxController driveStick = new CommandXboxController(0);
  private CommandXboxController wristStick = new CommandXboxController(1);

  public RobotContainer() {
    currentWristState = WristState.STOW;
    configureAutoChooser();
    configureBindings();
  }

  private void configureAutoChooser() {
    chooser.setDefaultOption("No Auto", Commands.runOnce(() -> System.out.print("NO AUTOS FOR YOU!")));
    chooser.addOption("Test", autonomous.test());
    chooser.addOption("Preloaded Doughnut", autonomous.preloadedDoughnut());
  }

  private void configureBindings() {
    // #region -- Wrist Stick Bindings --
    wristStick.povLeft()
        .whileTrue(Commands.sequence(WristState.L1.getAngleSetCommand(), Commands.runOnce(() -> {
          this.currentWristState = WristState.L1;
          SmartDashboard.putString("Current Position", currentWristState.getName());
        })));

    wristStick.povUp()
        .whileTrue(Commands.sequence(WristState.L2.getAngleSetCommand(), Commands.runOnce(() -> {
          this.currentWristState = WristState.L2;
          SmartDashboard.putString("Current Position", currentWristState.getName());
        })));

    wristStick.povRight()
        .whileTrue(Commands.sequence(WristState.L3.getAngleSetCommand(), Commands.runOnce(() -> {
          this.currentWristState = WristState.L3;
          SmartDashboard.putString("Current Position", currentWristState.getName());
        })));

    wristStick.b()
        .whileTrue(Commands.sequence(WristState.SHELF.getAngleSetCommand(), Commands.runOnce(() -> {
          this.currentWristState = WristState.SHELF;
          SmartDashboard.putString("Current Position", currentWristState.getName());
        })));

    wristStick.rightBumper()
        .whileTrue(Commands.sequence(WristState.INTAKESHELL.getAngleSetCommand(), Commands.runOnce(() -> {
          this.currentWristState = WristState.INTAKESHELL;
          SmartDashboard.putString("Current Position", currentWristState.getName());
        })));

    wristStick.leftBumper()
        .whileTrue(Commands.sequence(WristState.INTAKECELL.getAngleSetCommand(), Commands.runOnce(() -> {
          this.currentWristState = WristState.INTAKECELL;
          SmartDashboard.putString("Current Position", currentWristState.getName());
        })));

    wristStick.a()
        .whileTrue(Commands.sequence(WristState.STOW.getAngleSetCommand(), Commands.runOnce(() -> {
          this.currentWristState = WristState.STOW;
          SmartDashboard.putString("Current Position", currentWristState.getName());
        })));

    wristStick.y()
        .onTrue(Commands.runOnce(() -> {
          activeRotationSlow = rotationSlowRatio.getNumber();
          activeTranslationSlow = translationSlowRatio.getNumber();
        }))
        .onFalse(Commands.runOnce(() -> {
          activeRotationSlow = 1;
          activeTranslationSlow = 1;
        }));

    // wristStick.leftBumper()
    //     .whileTrue(wrist.outakeNestedCommand())
    //     .onFalse(wrist.stopMotorsCommand());

    // wristStick.povDown()
    //     .whileTrue(wrist.testAngle2Command())
    //     .onFalse(wrist.stopMotorsCommand());
    // #endregion

    // driveStick.rightBumper()
    // .whileTrue(wrist.outakeStopCommand())
    // .onFalse(wrist.stopMotorsCommand());

    csd.setDefaultCommand(
        csd.applyRequest(() -> csdRequest.withVelocityX(-driveStick.getLeftY() * maxTranslationProportion.getNumber())
            .withVelocityY(-driveStick.getLeftX() * maxTranslationProportion.getNumber() * activeTranslationSlow)
            .withRotationalRate(-driveStick.getRightX() * maxRotationProportion.getNumber() * activeRotationSlow)));

    driveStick.rightBumper()
        .whileTrue(endEffector.outakeShelfCommand())
        .whileFalse(endEffector.stopEndEffectorCommand());

    driveStick.rightTrigger(0.25)
        .whileTrue(endEffector.outakeShelfCommand())
        .whileFalse(endEffector.stopEndEffectorCommand());

    driveStick.leftTrigger(0.25)
        .whileTrue(endEffector.intakeCommand())
        .whileFalse(endEffector.stopEndEffectorCommand());
  }

  public Command getAutonomousCommand() {
    return chooser.getSelected();
  }
}
