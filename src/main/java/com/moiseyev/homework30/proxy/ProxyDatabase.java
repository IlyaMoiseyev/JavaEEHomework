package com.moiseyev.homework30.proxy;

import java.util.ArrayList;
import java.util.List;

public class ProxyDatabase implements Storage {
  private Database database;
  private final List<String> proxyRecords;

  public ProxyDatabase() {
    proxyRecords = new ArrayList<>();
  }

  @Override
  public String getData(int recordNumber) {
    if (recordNumber >= 0 && recordNumber < proxyRecords.size()) {
      System.out.println("Proxy record found: " + proxyRecords.get(recordNumber));
      return proxyRecords.get(recordNumber);
    } else {
      System.out.println("Record not found");
      return "No data";
    }
  }

  @Override
  public void putData(String record) {
    proxyRecords.add(record);
    System.out.println("In proxy database put record: " + record);
    checkNumberOfRecords();
  }

  public void initDatabase() {
    database = new Database(proxyRecords);
  }

  public void checkNumberOfRecords() {
    if (proxyRecords.size() == 2) {
      if (database == null) {
        initDatabase();
      } else {
        database.updateRecords(proxyRecords);
      }
      System.out.println("All proxy database records have been uploaded to the real database.");
      proxyRecords.clear();
      System.out.println("Proxy database has been cleared.");
    }
  }
}
