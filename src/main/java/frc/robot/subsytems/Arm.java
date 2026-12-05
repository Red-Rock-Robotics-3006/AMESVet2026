package frc.robot.subsytems;

import com.ctre.phoenix6.configs.CurrentLimitsConfigs;
import com.ctre.phoenix6.configs.MotionMagicConfigs;
import com.ctre.phoenix6.configs.MotorOutputConfigs;
import com.ctre.phoenix6.configs.Slot0Configs;
import com.ctre.phoenix6.controls.NeutralOut;
import com.ctre.phoenix6.signals.GravityTypeValue;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

// import frc.robot.redrocklib.logging.SmartDashboardNumber;
import frc.robot.redrocklib.wrappers.RedRockTalon;

public class Arm extends SubsystemBase {

    private static Arm instance = null;

    private final RedRockTalon armLeft = new RedRockTalon(22, "Arm/Arm Motor Left");
    private final RedRockTalon armRight = new RedRockTalon(41, "Arm/Arm Motor Right (follow)");

    // private SmartDashboardNumber currentThreshold = new SmartDashboardNumber("End
    // Effector/Current Threshold", 50);
    // private SmartDashboardNumber normalSpeed = new
    // SmartDashboardNumber("Arm/Reset/Normal Speed", -0.1);
    // private SmartDashboardNumber stoperSpeed = new
    // SmartDashboardNumber("Arm/Angles/Stoper Speed", 0.07);

    // private SmartDashboardNumber stowAngle = new
    // SmartDashboardNumber("Arm/Angles/Stow Angle", 0);

    // private SmartDashboardNumber nestedAngleWaitTime = new
    // SmartDashboardNumber("Arm/Angles/Outake Angles/nested wait time", 0.75);
    // private SmartDashboardNumber nestedAngleSpeed = new
    // SmartDashboardNumber("Arm/Angles/Outake Angles/nested speed", 0.1);

    // private SmartDashboardNumber intakeShellAngle = new
    // SmartDashboardNumber("Arm/Angles/Intake Angles/ Shell Angle", 10);
    // private SmartDashboardNumber intakeCellAngle = new
    // SmartDashboardNumber("Arm/Angles/Intake Angles/ Cell Angle", 20);

    // private SmartDashboardNumber outakeNestedAngle = new
    // SmartDashboardNumber("Arm/Angles/Outake Angles/ Nested Angle", 30);
    // private SmartDashboardNumber outakeDockAngle = new
    // SmartDashboardNumber("Arm/Angles/Outake Angles/ Dock Angle", 40);
    // private SmartDashboardNumber outakeL1Angle = new
    // SmartDashboardNumber("Arm/Angles/Outake Angles/ L1 Angle", -0.206055);
    // private SmartDashboardNumber outakeL2Angle = new
    // SmartDashboardNumber("Arm/Angles/Outake Angles/ L2 Angle", -0.995117);
    // private SmartDashboardNumber outakeL3Angle = new
    // SmartDashboardNumber("Arm/Angles/Outake Angles/ L3 Angle", -2.674072);
    // private SmartDashboardNumber outakeSecondaryL3Angle = new
    // SmartDashboardNumber("Arm/Angles/Outake Angles/ Special L3 Angle", 80);

    private Arm() {
        super();

        this.armLeft.withMotorOutputConfigs(
                new MotorOutputConfigs()
                        .withInverted(InvertedValue.CounterClockwise_Positive)
                        .withPeakForwardDutyCycle(1d)
                        .withPeakReverseDutyCycle(-1d)
                        .withNeutralMode(NeutralModeValue.Brake))
                .withSlot0Configs(
                        new Slot0Configs()
                                .withKA(0)
                                .withKS(0)
                                .withKV(0)
                                .withKP(2.7)
                                .withKI(0)
                                .withKD(0.1)
                                .withKG(0.22)
                                .withGravityType(GravityTypeValue.Arm_Cosine))
                .withMotionMagicConfigs(
                        new MotionMagicConfigs()
                                .withMotionMagicAcceleration(850)
                                .withMotionMagicCruiseVelocity(150)
                                .withMotionMagicJerk(10000000))
                .withSpikeThreshold(17)
                .withCurrentLimitConfigs(
                        new CurrentLimitsConfigs()
                                .withSupplyCurrentLimit(180)
                                .withSupplyCurrentLimitEnable(true)
                                .withStatorCurrentLimit(180)
                                .withStatorCurrentLimitEnable(true))
                .withTuningEnabled(false);
        // .withFollowerMotor(armRight.motor, MotorAlignmentValue.Opposed);

        this.armRight.withMotorOutputConfigs(
                new MotorOutputConfigs()
                        .withInverted(InvertedValue.Clockwise_Positive)
                        .withPeakForwardDutyCycle(1d)
                        .withPeakReverseDutyCycle(-1d)
                        .withNeutralMode(NeutralModeValue.Brake))
                .withSlot0Configs(
                        new Slot0Configs()
                                .withKA(0)
                                .withKS(0)
                                .withKV(0)
                                .withKP(2.7)
                                .withKI(0)
                                .withKD(0.1)
                                .withKG(0.22)
                                .withGravityType(GravityTypeValue.Arm_Cosine))
                .withMotionMagicConfigs(
                        new MotionMagicConfigs()
                                .withMotionMagicAcceleration(850)
                                .withMotionMagicCruiseVelocity(150)
                                .withMotionMagicJerk(10000000))
                .withSpikeThreshold(17)
                .withCurrentLimitConfigs(
                        new CurrentLimitsConfigs()
                                .withSupplyCurrentLimit(180)
                                .withSupplyCurrentLimitEnable(true)
                                .withStatorCurrentLimit(180)
                                .withStatorCurrentLimitEnable(true))
                .withTuningEnabled(false);
    }

    // private void setPosition(double position) {
    // armLeft.setMotionMagicPosition(position);
    // }

    // private void setNormalSpeed() {
    // armLeft.setMotionMagicVelocity(normalSpeed.getNumber());
    // }

    private void stopMotors() {
        armLeft.motor.setControl(new NeutralOut());
        armRight.motor.setControl(new NeutralOut());
    }

    // private void resetMotors() {
    // armLeft.resetMotor();
    // }

    // #region ----Commands as FAT as Your MOM----
    public Command intakeCellCommand() {
        return Commands.runOnce(() -> {
            this.armLeft.setMotionMagicPosition(4.156494);
            this.armRight.setMotionMagicPosition(1.726074);
        }, this);
    }

    public Command intakeShellCommand() {
        return Commands.runOnce(() -> {
            this.armLeft.setMotionMagicPosition(5.017822);
            this.armRight.setMotionMagicPosition(2.08308);
        }, this);
    }

    // public Command outakeCellAngleCommand() {
    // return Commands.runOnce(() -> setPosition(outakeNestedAngle.getNumber()),
    // this);
    // }

    // public Command outakeShellAngleCommand() {
    // return Commands.runOnce(() -> setPosition(outakeDockAngle.getNumber()),
    // this);
    // }

    // public Command outakeNestedAngleCommand() {
    // return Commands.runOnce(() -> setPosition(outakeNestedAngle.getNumber()),
    // this);
    // }
    // public Command outakeNestedAngleCommand() {
    // return
    // Commands.defer(
    // () -> Commands.runOnce(() -> {
    // this.armLeft.setMotionMagicPosition(0.723);
    // this.armRight.setMotionMagicPosition(0.546);
    // }, this), Set.of(this)
    // );
    // }
    public Command outakeNestedCommand() {
        // return Commands.deadline(
        // Commands.waitSeconds(nestedAngleWaitTime.getNumber()),
        // Commands.runOnce(() -> {
        // this.armLeft.motor.setControl(new
        // DutyCycleOut(nestedAngleSpeed.getNumber()));
        // this.armRight.motor.setControl(new
        // DutyCycleOut(nestedAngleSpeed.getNumber()));
        // }, this));
        return Commands.runOnce(() -> {
            this.armLeft.setMotionMagicPosition(0.781494);
            this.armRight.setMotionMagicPosition(0.238037);
        }, this);
    }

    public Command testAngle2Command() {
        return Commands.runOnce(() -> {
            this.armLeft.setMotionMagicPosition(3.031);
            this.armRight.setMotionMagicPosition(1.229);
        }, this);
    }

    public Command outakeStopCommand() {
        return Commands.runOnce(() -> {
            this.armLeft.setMotionMagicVelocity(0);
            this.armRight.setMotionMagicVelocity(0);
        }, this);
    }

    public Command outakeL1AngleCommand() {
        return Commands.runOnce(() -> {
            this.armLeft.setMotionMagicPosition(0.781494);
            this.armRight.setMotionMagicPosition(0.238037);
        }, this);
    }

    public Command outakeL2AngleCommand() {
        return Commands.runOnce(() -> {
            this.armLeft.setMotionMagicPosition(0.781494);
            this.armRight.setMotionMagicPosition(0.238037);
        }, this);
    }

    public Command outakeL3AngleCommand() {
        return Commands.runOnce(() -> {
            this.armLeft.setMotionMagicPosition(0.781494);
            this.armRight.setMotionMagicPosition(0.238037);
        }, this);
    }

    public Command stopMotorsCommand() {
        return Commands.runOnce(() -> stopMotors(), this);
    }

    public Command stowAngleCommand() {
        return Commands.sequence(
            Commands.runOnce(() -> {
                this.armLeft.setMotionMagicPosition(0.781494);
                this.armRight.setMotionMagicPosition(0.238037);
            }, this),
            Commands.waitSeconds(1.2),
            stopMotorsCommand());
        // return Commands.runOnce(() -> {
        // this.armLeft.setMotionMagicPosition(0.621582);
        // this.armRight.setMotionMagicPosition(0.121582);
        // }, this);
    }
    // #endregion

    public static Arm getInstance() {
        if (instance == null) {
            instance = new Arm();
            return instance;
        } else {
            return instance;
        }
    }

    @Override
    public void periodic() {
        armLeft.update();
        armRight.update();
    }
}