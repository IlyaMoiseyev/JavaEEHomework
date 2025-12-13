package com.moiseyev.homework29.l;

public class Tiger extends Animal {
  public Tiger() {}

  public Tiger(String name, int age, String habitat) {
    super(name, age, habitat);
  }

  @Override
  public void eat() {
    System.out.println("Tiger eating...");
  }

  @Override
  public void sleep() {
    System.out.println("Tiger sleeping...");
  }

  public void huntingForPrey() {
    System.out.println("Tiger is hunting for prey...");
  }
}
