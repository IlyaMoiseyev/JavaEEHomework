package com.moiseyev.homework31.adapter;

public class Main {
  public static void main(String[] args) {
    TypeCCharger charger = new MicroUSBToTypeCAdapter(new DeviceWithMicroUSBPlug());
    charger.chargeDeviceWithTypeCPlug();
  }
}
