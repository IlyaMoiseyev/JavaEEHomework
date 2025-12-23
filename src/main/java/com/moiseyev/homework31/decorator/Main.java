package com.moiseyev.homework31.decorator;

import com.moiseyev.homework31.decorator.function.Lantern;
import com.moiseyev.homework31.decorator.function.WirelessCharging;

public class Main {
  public static void main(String[] args) {
    Powerbank samsungPowerbank = new SamsungPowerbank();
    samsungPowerbank.charge();
    System.out.println("-----------------------");
    samsungPowerbank = new WirelessCharging(samsungPowerbank);
    samsungPowerbank.charge();
    System.out.println("-----------------------");
    samsungPowerbank = new Lantern(samsungPowerbank);
    samsungPowerbank.charge();
  }
}
