package com.moiseyev.homework29.o;

public class Report {
  private final StringBuffer report;

  public Report(ReportGenerator reportGenerator) {
    report = reportGenerator.generateReport();
  }

  public StringBuffer getReport() {
    return report;
  }
}
