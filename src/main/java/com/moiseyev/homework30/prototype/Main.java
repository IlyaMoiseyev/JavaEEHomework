package com.moiseyev.homework30.prototype;

public class Main {
  public static void main(String[] args) {
    User userOne = new User();
    userOne.setName("Jon");
    userOne.setAge(25);
    userOne.setEmail("jon@mail.com");
    userOne.setId(143522);

    User copyUserOne = userOne.clone();
    System.out.println("First user: " + userOne);
    System.out.println("Cloned user: " + copyUserOne);

    copyUserOne.setName("Tom");
    System.out.println("Cloned user: " + copyUserOne);
  }
}
