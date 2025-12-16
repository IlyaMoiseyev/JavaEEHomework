package com.moiseyev.homework30.builder;

public class Main {
  public static void main(String[] args) {
    Door woodDoor = new DoorBuilder()
            .setMaterial("wood")
            .setHeight(200)
            .setWidth(120)
            .setColor("white")
            .setHandleType("metal")
            .setLockContains(true)
            .build();

    System.out.println(woodDoor);
  }
}
