package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.commands.arm.ArmToAngle;
import frc.robot.commands.intake.RunIntake;
import frc.robot.constants.ArmConstants;
import frc.robot.constants.IntakeConstants;
import frc.robot.subsystems.arm.Arm;
import frc.robot.subsystems.intake.Intake;

public final class Autos {
  private Autos() {}

  /** Stretch: intake for 1.5 seconds, then raise the arm. */
  public static Command intakeThenRaise(Intake intake, Arm arm) {
    return new RunIntake(intake, IntakeConstants.INTAKE_SPEED).withTimeout(1.5).andThen(new ArmToAngle(arm, ArmConstants.UP_ANGLE));
  }
}
