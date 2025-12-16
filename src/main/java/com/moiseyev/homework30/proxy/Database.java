package com.moiseyev.homework30.proxy;

import java.util.ArrayList;
import java.util.List;

public class Database implements Storage {
  private final List<String> records;

  public Database(List<String> records) {
    this.records = new ArrayList<>(records);
    System.out.println("Initializing the database and filling in records!");
    PrinterService.printDatabaseRecords(this.records, "Record in real database");
  }

  @Override
  public String getData(int recordNumber) {
    if (records != null && recordNumber >= 0 && recordNumber < records.size()) {
      return records.get(recordNumber);
    }
    return "No data";
  }

  @Override
  public void putData(String record) {
    records.add(record);
  }

  public void updateRecords(List<String> newRecords) {
    this.records.addAll(newRecords);
    PrinterService.printDatabaseRecords(records, "Record in real database");
  }
}
