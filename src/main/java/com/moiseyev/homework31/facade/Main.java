package com.moiseyev.homework31.facade;

public class Main {
  public static void main(String[] args) {
    ShopFacade candyShop = new CandyShop();
    candyShop.shopIsOpen();
    candyShop.sellProduct(1);
    candyShop.shopIsClosed();
  }
}
