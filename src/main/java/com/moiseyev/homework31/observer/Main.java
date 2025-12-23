package com.moiseyev.homework31.observer;

public class Main {
  public static void main(String[] args) {
    EngineObserver ecu = new ECU();
    EngineObserver dashboard = new Dashboard();
    EngineObserver safetySystem = new SafetySystem();
    Engine audiEngine = new Engine();

    audiEngine.subscribe(ecu);
    audiEngine.subscribe(dashboard);
    audiEngine.subscribe(safetySystem);

    audiEngine.setRPM(7500);
  }
}
