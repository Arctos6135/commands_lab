package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.commands.Autos;
import frc.robot.commands.arm.ArmToAngle;
import frc.robot.commands.arm.ManualArm;
import frc.robot.commands.intake.RunIntake;
import frc.robot.constants.ArmConstants;
import frc.robot.constants.ControllerConstants;
import frc.robot.constants.IntakeConstants;
import frc.robot.subsystems.arm.Arm;
import frc.robot.subsystems.intake.Intake;

/** Where the robot's parts, the controller and the button bindings live. */
public class RobotContainer {
  private final CommandXboxController driver = new CommandXboxController(ControllerConstants.DRIVER_CONTROLLER);

  public final Intake intake = new Intake();
  public final Arm arm = new Arm();

  public RobotContainer() {
    // TODO Part 3: make ManualArm the arm's default command, reading the left
    // stick:
    // arm.setDefaultCommand(new ManualArm(arm, () -> -driver.getLeftY()));
    // (VS Code will offer to add the import for ManualArm.)
    arm.setDefaultCommand(new ManualArm(arm, () -> -driver.getLeftY()));

    configureBindings();
  }

  private void configureBindings() {
    // TODO Part 2: hold A to run new RunIntake(intake,
    // IntakeConstants.INTAKE_SPEED)
    // driver.a().whileTrue(...);
    driver.a().whileTrue(new RunIntake(intake, IntakeConstants.INTAKE_SPEED));
    // driver.a().onTrue(
    //     Commands.runOnce(() -> System.out.println("A PRESSED")));
    // TODO Part 2: hold B to run it at IntakeConstants.EJECT_SPEED
    driver.b().whileTrue(new RunIntake(intake, IntakeConstants.EJECT_SPEED));

    // TODO Part 4: tap Y for new ArmToAngle(arm, ArmConstants.UP_ANGLE),
    // and X for ArmConstants.DOWN_ANGLE. (Use onTrue.)
    driver.y().onTrue(new ArmToAngle(arm, ArmConstants.UP_ANGLE));
    driver.x().onTrue(new ArmToAngle(arm, ArmConstants.DOWN_ANGLE));
  }

  public Command getAutonomousCommand() {
    return Autos.intakeThenRaise(intake, arm);
  }
}
