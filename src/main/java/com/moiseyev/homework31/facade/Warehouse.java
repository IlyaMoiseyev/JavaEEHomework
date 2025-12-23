package com.moiseyev.homework31.facade;

import java.util.List;

public class Warehouse {
  private final List<String> candyList;

  public Warehouse() {
    candyList = List.of("lollipop", "chocolate", "marshmallow");
  }

  public String getCandyById(int candyId) {
    if (candyId >= 0 && candyId < candyList.size()) {
      return candyList.get(candyId);
    } else {
      return "Not Found";
    }
  }
}
