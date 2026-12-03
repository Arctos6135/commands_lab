package frc.robot.commands.intake;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.intake.Intake;

/** Runs the intake at one speed until the command ends. */
public class RunIntake extends Command {
  private final Intake intake;
  private final double speed;

  public RunIntake(Intake intake, double speed) {
    this.intake = intake;
    this.speed = speed;
    
    addRequirements(intake);
  }

  @Override
  public void initialize() {
    intake.setSpeed(speed);
  }

  @Override
  public void end(boolean interrupted) {
    intake.setSpeed(0.0);
  }

  // No isFinished(): it returns false by default, so this runs until it is interrupted.
}
