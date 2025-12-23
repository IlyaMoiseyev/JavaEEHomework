package com.moiseyev.homework31.decorator.function;

import com.moiseyev.homework31.decorator.PowerbankDecorator;
import com.moiseyev.homework31.decorator.Powerbank;

public class Lantern extends PowerbankDecorator {
  public Lantern(Powerbank powerbank) {
    super(powerbank);
  }

  @Override
  public void charge() {
    super.charge();
    turnOnFlashlight();
  }

  public void turnOnFlashlight() {
    System.out.println("Turning on flashlight!");
  }
}
