package com.moiseyev.homework30.proxy;

public interface Storage {
  String getData(int recordNumber);

  void putData(String record);
}
