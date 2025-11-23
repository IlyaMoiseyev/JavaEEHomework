package com.moiseyev.homework23.service;

import java.util.Scanner;

/* Задача №1:
   Написать программу для парсинга xml документа. Необходимо распарсить xml документ и
   содержимое тегов line записать в другой документ. Название файла для записи должно
   состоять из значений тегов и имеет вид: <firstName>_<lastName>_<title>.txt

   Задача *:
   Дополнительно реализовать следующий функционал: если с консоли введено значение 1
   - распарсить документ с помощью SAX, если с консоли введено значение 2 - распарсить
   документ с помощью DOM. */

public final class ApplicationLaunchService {
  private ApplicationLaunchService() {}

  public static void main(String[] args) {
    launchApplication();
  }

  public static void launchApplication() {
    Scanner scanner = new Scanner(System.in);
    System.out.println("The parsing application is running!");
    boolean isAlive = true;

    while (isAlive) {
      printingNavigationOnTheFunctionality();
      int userChoice = scanner.nextInt();
      switch (userChoice) {
        case 1 -> SAXHandler.launchSAXHandler();
        case 2 -> DOMParser.launchDOMParser();
        case 3 -> isAlive = false;
      }
    }
    System.out.println("The work of the parsing application is complete!");
    scanner.close();
  }

  public static void printingNavigationOnTheFunctionality() {
    System.out.println("Please make your choice:");
    System.out.println("1 - starting SAX parser.");
    System.out.println("2 - starting DOM parser.");
    System.out.println("3 - exiting the app.");
  }
}
