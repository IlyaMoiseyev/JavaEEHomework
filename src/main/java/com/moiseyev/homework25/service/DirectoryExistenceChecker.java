package com.moiseyev.homework25.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public final class DirectoryExistenceChecker {
  private DirectoryExistenceChecker() {
  }

  public static void checkingDirectoryExistence(String pathToDirectory) {
    Path directoryPath = Paths.get(pathToDirectory);
    if (!Files.exists(directoryPath)) {
      try {
        Files.createDirectory(directoryPath);
      } catch (IOException ex) {
        System.err.println(ex.getMessage());
      }
    }
  }
}
