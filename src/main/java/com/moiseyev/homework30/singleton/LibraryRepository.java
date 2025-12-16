package com.moiseyev.homework30.singleton;

import java.util.ArrayList;
import java.util.List;

public final class LibraryRepository {
  private static LibraryRepository libraryRepository;
  private final List<Book> bookList;

  private LibraryRepository() {
    bookList = new ArrayList<Book>();
  }

  public List<Book> getBookList() {
    return bookList;
  }

  public static synchronized LibraryRepository getLibraryRepository() {
    if (libraryRepository == null) {
      libraryRepository = new LibraryRepository();
    }
    return libraryRepository;
  }
}
