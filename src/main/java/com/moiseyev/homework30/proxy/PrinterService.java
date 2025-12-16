package com.moiseyev.homework30.proxy;

import java.util.List;

public abstract class PrinterService {
  private PrinterService() {
  }

  public static void printDatabaseRecords(List<String> records, String databaseType) {
    for (String record : records) {
      System.out.println(databaseType + " - " + record);
    }
  }
}
