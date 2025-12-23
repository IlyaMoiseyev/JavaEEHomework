package com.moiseyev.homework31.strategy;

public class Main {
  public static void main(String[] args) {
    FuelSupplySystem fuelSystem = new FuelSupplySystem(new RegularFuelStrategy());
    fuelSystem.startFuelSystem(5);
    fuelSystem.setFuelStrategy(new AggressiveFuelStrategy(2));
    fuelSystem.startFuelSystem(5);
  }
}
