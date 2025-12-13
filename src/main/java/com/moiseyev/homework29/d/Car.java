package com.moiseyev.homework29.d;

public class Car {
  private final String brand;
  private final Engine engine;

  public Car(Engine engine, String brand) {
    this.engine = engine;
    this.brand = brand;
  }

  public void drive() {
    engine.start();
    System.out.println("Car " + getBrand() + " is driving!");
  }

  public String getBrand() {
    return brand;
  }
}
