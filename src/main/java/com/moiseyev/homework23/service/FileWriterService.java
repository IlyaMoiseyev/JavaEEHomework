package com.moiseyev.homework23.service;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public final class FileWriterService {
  private  FileWriterService() {}

  public static void launchFileWriterService(String fileName, StringBuilder fileContent) {
    checkingDirectoryExistence(PathsStorageService.PATH_TO_DATA_DIRECTORY);
    try (BufferedWriter writer = new BufferedWriter(
            new FileWriter(PathsStorageService.PATH_TO_DATA_DIRECTORY + fileName))) {
      writer.write(fileContent.toString());
    } catch (IOException ex) {
      System.err.println(ex.getMessage());
    }
  }

  public static void checkingDirectoryExistence(String path) {
    Path targetDir = Paths.get(path);
    if (!Files.exists(targetDir)) {
      try {
        Files.createDirectory(targetDir);
      } catch (IOException ex) {
        System.err.println(ex.getMessage());
      }
    }
  }
}
