package com.moiseyev.homework30.factory;

public class Main {
  public static void main(String[] args) {
    DeveloperFactory devFactory = new JavaDeveloperFactory();
    Developer developer = devFactory.createDeveloper();
    developer.writingCode();
  }
}
