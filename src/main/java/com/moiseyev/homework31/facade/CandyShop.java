package com.moiseyev.homework31.facade;

public class CandyShop implements ShopFacade {
  private final Seller candySeller;
  private final Warehouse warehouse;

  CandyShop() {
    candySeller = new Seller("Jon", 98);
    warehouse = new Warehouse();
  }

  @Override
  public void shopIsOpen() {
    System.out.println("The candy shop has opened!");
  }

  @Override
  public void sellProduct(int productId) {
    if (!warehouse.getCandyById(productId).equals("Not Found")) {
      System.out.println(candySeller.getName() + " sells: " + warehouse.getCandyById(productId));
    } else {
      System.out.println("These candies are over(");
    }
  }

  @Override
  public void shopIsClosed() {
    System.out.println("The candy shop is closed. Come back tomorrow!");
  }
}
