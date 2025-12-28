// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix6.controls.DutyCycleOut;
import com.ctre.phoenix6.controls.VoltageOut;
import com.ctre.phoenix6.hardware.TalonFX;
import com.revrobotics.spark.SparkMax;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class MotorSubsystem extends SubsystemBase {

  /** Creates a new motorSubsystem. */
  final TalonFX motor = new TalonFX(10);
  final VoltageOut m_request = new VoltageOut(0);
  final SparkMax motor2 = new SparkMax(11, SparkMax.MotorType.kBrushless);
  public double motorvoltage;

  public MotorSubsystem() {}


  public void setVoltage(double voltage){
    motor.setControl(m_request.withOutput(voltage));
    motor2.setVoltage(voltage); 
  }
  
  public double getVoltage(int mode) {
    switch (mode) {
      case 0: return 0.0;
      case 1: return 6.0;
      case 2: return -6.0;
      default: 
        return 0;
    }
  }

  
  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
}
