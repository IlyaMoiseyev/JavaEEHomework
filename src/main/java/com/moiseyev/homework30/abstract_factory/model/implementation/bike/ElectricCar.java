package com.moiseyev.homework30.abstract_factory.model.implementation.bike;

import com.moiseyev.homework30.abstract_factory.model.Car;

public class ElectricCar implements Car {
  @Override
  public void startEngine() {
    System.out.println("Electric car start engine");
  }
}
