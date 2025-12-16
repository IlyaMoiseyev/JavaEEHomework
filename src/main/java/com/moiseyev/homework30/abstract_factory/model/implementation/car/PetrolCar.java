package com.moiseyev.homework30.abstract_factory.model.implementation.car;

import com.moiseyev.homework30.abstract_factory.model.Car;

public class PetrolCar implements Car {
  @Override
  public void startEngine() {
    System.out.println("Petrol car start engine");
  }
}
