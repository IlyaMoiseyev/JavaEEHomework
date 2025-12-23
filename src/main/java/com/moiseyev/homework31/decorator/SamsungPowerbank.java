package com.moiseyev.homework31.decorator;

public class SamsungPowerbank implements Powerbank {
  @Override
  public void charge() {
    System.out.println("I charge devices using the typeC connector.");
  }
}
