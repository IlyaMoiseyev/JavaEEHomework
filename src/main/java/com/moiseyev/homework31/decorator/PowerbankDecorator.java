package com.moiseyev.homework31.decorator;

public class PowerbankDecorator implements Powerbank {
  private final Powerbank powerbank;

  public PowerbankDecorator(Powerbank powerbank) {
    this.powerbank = powerbank;
  }

  @Override
  public void charge() {
    powerbank.charge();
  }
}
