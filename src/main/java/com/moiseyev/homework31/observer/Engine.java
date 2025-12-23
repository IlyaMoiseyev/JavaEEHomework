package com.moiseyev.homework31.observer;

import java.util.ArrayList;
import java.util.List;

public class Engine {
  private final List<EngineObserver> observers;
  private int rpm;

  public Engine() {
    observers = new ArrayList<>();
  }

  public void subscribe(EngineObserver observer) {
    observers.add(observer);
  }

  public void unsubscribe(EngineObserver observer) {
    observers.remove(observer);
  }

  public void setRPM(int rpm) {
    this.rpm = rpm;
    notifyObservers();
  }

  public void notifyObservers() {
    for (EngineObserver observer : observers) {
      observer.updateRPM(rpm);
    }
  }
}
