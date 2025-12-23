package com.moiseyev.homework31.strategy;

public class AggressiveFuelStrategy implements FuelStrategy {
  private final double multiplier;

  public AggressiveFuelStrategy(double multiplier) {
    this.multiplier = multiplier;
  }

  @Override
  public void injectFuel(double milliliters) {
    milliliters *= multiplier;
    System.out.println("Aggressive driving mode!!! Inject " + milliliters + " milliliters of fuel!");
  }
}
