// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.MotorSubsytem;

/* You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */
public class MotorCommand extends Command {
  /** Creates a new MotorCommand. */
  private final MotorSubsytem m_MotorSubsytem;

  public MotorCommand(MotorSubsytem motorSubsytem) {
    // Use addRequirements() here to declare subsystem dependencies.
    m_MotorSubsytem = motorSubsytem;
    addRequirements(motorSubsytem);
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {
    m_MotorSubsytem.runMotor();
  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {

  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
    m_MotorSubsytem.stopMotor();
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return false;
  }
}
