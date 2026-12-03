package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.commands.Autos;
import frc.robot.commands.intake.RunIntake;
import frc.robot.constants.ArmConstants;
import frc.robot.constants.ControllerConstants;
import frc.robot.constants.IntakeConstants;
import frc.robot.subsystems.arm.Arm;
import frc.robot.subsystems.intake.Intake;
import frc.robot.commands.arm.ArmToAngle;
import frc.robot.commands.arm.ManualArm;;

/** Where the robot's parts, the controller and the button bindings live. */
public class RobotContainer {
  private final CommandXboxController driver =
      new CommandXboxController(ControllerConstants.DRIVER_CONTROLLER);

  public final Intake intake = new Intake();
  public final Arm arm = new Arm();

  public RobotContainer() {
    arm.setDefaultCommand(
      new ManualArm(arm, () -> -driver.getLeftY()));

    configureBindings();
  }

  private void configureBindings() {
    driver.a().whileTrue(new RunIntake(intake, IntakeConstants.INTAKE_SPEED));

    driver.b().whileTrue(new RunIntake(intake, IntakeConstants.EJECT_SPEED));

    driver.y().onTrue(new ArmToAngle(arm, ArmConstants.UP_ANGLE));
    driver.x().onTrue(new ArmToAngle(arm, ArmConstants.DOWN_ANGLE));
  }

  public Command getAutonomousCommand() {
    return Autos.intakeThenRaise(intake, arm);
  }
}
