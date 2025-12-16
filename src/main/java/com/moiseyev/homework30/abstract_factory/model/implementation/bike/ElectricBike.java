package com.moiseyev.homework30.abstract_factory.model.implementation.bike;

import com.moiseyev.homework30.abstract_factory.model.Bike;

public class ElectricBike implements Bike {
  @Override
  public void startEngine() {
    System.out.println("Electric bike start engine!");
  }
}
