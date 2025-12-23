package com.moiseyev.homework31.observer;

public class SafetySystem implements EngineObserver {
  @Override
  public void updateRPM(int rpm) {
    if (rpm > 7000) {
      System.out.println("SafetySystem: warning - rpm is too high!");
    }
  }
}
