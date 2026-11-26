package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.commands.intake.RunIntake;
import frc.robot.subsystems.arm.Arm;
import frc.robot.subsystems.intake.Intake;
import frc.robot.commands.arm.ArmToAngle;

public final class Autos {
  private Autos() {}

  /** Stretch: intake for 1.5 seconds, then raise the arm. */
  public static Command intakeThenRaise(Intake intake, Arm arm) {
    return new RunIntake(intake, 0).withTimeout(1.5).andThen(new ArmToAngle(arm, 90));
    
    
  }
}
