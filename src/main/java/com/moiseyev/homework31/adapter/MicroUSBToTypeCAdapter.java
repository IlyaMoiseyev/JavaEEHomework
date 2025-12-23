package com.moiseyev.homework31.adapter;

public record MicroUSBToTypeCAdapter(DeviceWithMicroUSBPlug deviceWithMicroUSB) implements TypeCCharger {

  @Override
  public void chargeDeviceWithTypeCPlug() {
    deviceWithMicroUSB.chargeDeviceWithMicroUSBCharger();
  }
}
