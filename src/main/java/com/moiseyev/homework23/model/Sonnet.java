package com.moiseyev.homework23.model;

public class Sonnet {
  private String title;
  private StringBuilder fileContent;
  private Author author;

  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public StringBuilder getFileContent() {
    return fileContent;
  }

  public void setFileContent(StringBuilder fileContent) {
    this.fileContent = fileContent;
  }

  public Author getAuthor() {
    return author;
  }

  public void setAuthor(Author author) {
    this.author = author;
  }
}
