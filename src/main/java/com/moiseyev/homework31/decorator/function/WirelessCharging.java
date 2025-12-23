package com.moiseyev.homework31.decorator.function;

import com.moiseyev.homework31.decorator.PowerbankDecorator;
import com.moiseyev.homework31.decorator.Powerbank;

public class WirelessCharging extends PowerbankDecorator {
  public WirelessCharging(Powerbank powerbank) {
    super(powerbank);
  }

  @Override
  public void charge() {
    super.charge();
    wirelessCharging();
  }

  public void wirelessCharging() {
    System.out.println("I charge devices without a cable!");
  }
}
