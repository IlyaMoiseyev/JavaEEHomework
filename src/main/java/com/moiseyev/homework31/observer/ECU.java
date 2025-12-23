package com.moiseyev.homework31.observer;

public class ECU implements EngineObserver {
  @Override
  public void updateRPM(int rpm) {
    if (rpm < 6000) {
      System.out.println("ECU: normal operation, RPM = " + rpm);
    } else {
      System.out.println("ECU: fuel supply restriction (engine protection)");
    }
  }
}
