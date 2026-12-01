// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class MotorSubsytem extends SubsystemBase {
  /** Creates a new MotorSubsytem. */
  
  private final SparkMax motor;

  public MotorSubsytem() {
    motor = new SparkMax(Constants.MotorConstants.motorID, MotorType.kBrushless);
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
    //System.out.println("MotorType: "+getMotorType());
  }

  public MotorType getMotorType() {
    return motor.getMotorType();
  }

  public void runMotor() {
    motor.set(0.5);
  }

  public void stopMotor() {
    motor.set(0);
  }

  public Command runMotorCommand() {
    return runOnce(
      () -> runMotor()
    );
  }

  public Command motorCommandCycle() {
    return startEnd(
      () -> runMotor(),
      this::stopMotor
      );
  }
}
