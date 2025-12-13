package com.moiseyev.homework29.l;

public class Dog extends Animal {
  public Dog() {}

  public Dog(String name, int age, String habitat) {
    super(name, age, habitat);
  }

  @Override
  public void eat() {
    System.out.println("Dog eating...");
  }

  @Override
  public void sleep() {
    System.out.println("Dog sleeping...");
  }

  public void playingWithHost() {
    System.out.println("Dog playing with host...");
  }
}
