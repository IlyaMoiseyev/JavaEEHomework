package com.moiseyev.homework30.abstract_factory.model.implementation.car;

import com.moiseyev.homework30.abstract_factory.model.Bike;

public class PetrolBike implements Bike {
  @Override
  public void startEngine() {
    System.out.println("Petrol bike start engine!");
  }
}
