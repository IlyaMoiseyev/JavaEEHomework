package com.moiseyev.homework30.singleton;

import java.util.List;

public class Main {
  public static void main(String[] args) {
    LibraryRepository repository = LibraryRepository.getLibraryRepository();
    List<Book> bookList = repository.getBookList();

    bookList.add(new Book("Hamlet", "William Shakespeare"));
    bookList.add(new Book("Crime and punishment", "Fyodor Dostoevsky"));

    bookList.forEach(n -> System.out.println(n.getAuthor() + " - " + n.getTitle()));
  }
}
