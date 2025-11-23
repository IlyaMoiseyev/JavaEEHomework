package com.moiseyev.homework23.service;

import com.moiseyev.homework23.model.Author;
import com.moiseyev.homework23.model.Sonnet;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import java.io.File;
import java.io.IOException;

public class SAXHandler extends DefaultHandler {
  private Sonnet sonnet;
  private Author author;
  private boolean isFirstName;
  private boolean isLastName;
  private boolean isTitle;
  private boolean isLine;

  public static void launchSAXHandler() {
    try {
      SAXParserFactory factory = SAXParserFactory.newInstance();
      SAXParser saxParser = factory.newSAXParser();
      SAXHandler saxHandler = new SAXHandler();
      saxParser.parse(new File(PathsStorageService.PATH_TO_FILE), saxHandler);
      String fileName = saxHandler.author.getFirstName() + "_"
              + saxHandler.author.getLastName() + "_"
              + saxHandler.sonnet.getTitle() + ".txt";
      FileWriterService.launchFileWriterService(fileName, saxHandler.sonnet.getFileContent());
    } catch (SAXException | ParserConfigurationException | IOException ex) {
      System.err.println(ex.getMessage());
    }
  }

  @Override
  public void startElement(String uri, String localName, String qName, Attributes attributes) throws SAXException {
    if (qName.equals("sonnet")) {
      sonnet = new Sonnet();
    }
    if (qName.equals("author")) {
      author = new Author();
    }
    if (qName.equals("lastName")) {
      isLastName = true;
    }
    if (qName.equals("firstName")) {
      isFirstName = true;
    }
    if (qName.equals("title")) {
      isTitle = true;
    }
    if (qName.equals("lines")) {
      sonnet.setFileContent(new StringBuilder());
    }
    if (qName.equals("line")) {
      isLine = true;
    }
  }

  @Override
  public void characters(char[] ch, int start, int length) throws SAXException {
    if (isTitle) {
      sonnet.setTitle(String.valueOf(ch, start, length).trim());
      isTitle = false;
    }
    if (isFirstName) {
      author.setFirstName(String.valueOf(ch, start, length).trim());
      isFirstName = false;
    }
    if (isLastName) {
      author.setLastName(String.valueOf(ch, start, length).trim());
      isLastName = false;
    }
    if (isLine) {
      sonnet.getFileContent().append(String.valueOf(ch, start, length).trim()).append("\n");
      isLine = false;
    }
  }

  @Override
  public void endElement(String uri, String localName, String qName) throws SAXException {
    if (qName.equals("author")) {
      sonnet.setAuthor(author);
    }
  }
}
