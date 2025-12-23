package com.moiseyev.homework31.observer;

public class Dashboard implements EngineObserver {
  @Override
  public void updateRPM(int rpm) {
    System.out.println("Dashboard: The tachometer needle shows " + rpm + " rpm.");
  }
}
