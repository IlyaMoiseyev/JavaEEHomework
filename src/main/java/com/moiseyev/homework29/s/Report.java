package com.moiseyev.homework29.s;

public class Report {
  private final StringBuffer report;

  public Report(ReportGeneratorService reportGenerator) {
    report = reportGenerator.generateReport();
  }

  public StringBuffer getReport() {
    return report;
  }
}
