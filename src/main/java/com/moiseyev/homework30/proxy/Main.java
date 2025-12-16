package com.moiseyev.homework30.proxy;

public class Main {
  public static void main(String[] args) {
    Storage storage = new ProxyDatabase();
    storage.putData("record 1");
    storage.putData("record 2");
    storage.putData("record 3");
    storage.putData("record 4");
    storage.putData("record 5");
    storage.putData("record 6");
  }
}
