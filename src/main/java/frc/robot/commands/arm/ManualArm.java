package frc.robot.commands.arm;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.constants.ArmConstants;
import frc.robot.subsystems.arm.Arm;
import java.util.function.DoubleSupplier;

/** Drives the arm from a joystick. Used as the arm's default command. */
public class ManualArm extends Command {
  private final Arm arm;
  private final DoubleSupplier stick;

  public ManualArm(Arm arm, DoubleSupplier stick) {
    this.arm = arm;
    this.stick = stick;

    addRequirements(arm);
  }

  @Override
  public void execute() {
    double armInput = stick.getAsDouble();
    armInput = MathUtil.applyDeadband(armInput, ArmConstants.STICK_DEADBAND);
    arm.setSpeed(armInput);
  }

  @Override
  public void end(boolean interrupted) {
    arm.setSpeed(0);
  }
}
