package com.moiseyev.homework29.o;

public class SomeReportGenerator implements ReportGenerator {
  @Override
  public StringBuffer generateReport() {
    return new  StringBuffer("Some report");
  }
}
