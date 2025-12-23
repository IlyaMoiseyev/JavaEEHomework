package com.moiseyev.homework31.strategy;

public class FuelSupplySystem {
  private FuelStrategy fuelStrategy;

  FuelSupplySystem(FuelStrategy fuelStrategy) {
    this.fuelStrategy = fuelStrategy;
  }

  public void setFuelStrategy(FuelStrategy fuelStrategy) {
    this.fuelStrategy = fuelStrategy;
  }

  public void startFuelSystem(double milliliters) {
    fuelStrategy.injectFuel(milliliters);
  }
}
