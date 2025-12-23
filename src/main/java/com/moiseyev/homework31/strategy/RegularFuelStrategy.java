package com.moiseyev.homework31.strategy;

public class RegularFuelStrategy implements FuelStrategy {

  @Override
  public void injectFuel(double milliliters) {
    System.out.println("Calm driving mode, inject " + milliliters + " milliliters of fuel.");
  }
}
