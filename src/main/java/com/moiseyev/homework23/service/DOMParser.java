package com.moiseyev.homework23.service;

import com.moiseyev.homework23.model.Author;
import com.moiseyev.homework23.model.Sonnet;
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import java.io.File;
import java.io.IOException;

public final class DOMParser {
  private final static Integer SINGLE_ELEMENT = 1;
  private final static Integer ZERO_INDEX = 0;

  private DOMParser() {}

  public static void launchDOMParser() {
    try {
      DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
      Document document = factory.newDocumentBuilder().parse(new File(PathsStorageService.PATH_TO_FILE));
      document.getDocumentElement().normalize();

      Author author = new Author();
      Sonnet sonnet = new Sonnet();
      author.setFirstName(String.valueOf(getTextContentByTagName(document, "firstName")));
      author.setLastName(String.valueOf(getTextContentByTagName(document, "lastName")));
      sonnet.setTitle(String.valueOf(getTextContentByTagName(document, "title")));
      sonnet.setAuthor(author);
      sonnet.setFileContent(getTextContentByTagName(document, "line"));

      String fileName = author.getFirstName() + "_" + author.getLastName() + "_" + sonnet.getTitle() + ".txt";
      FileWriterService.launchFileWriterService(fileName, sonnet.getFileContent());
    } catch (ParserConfigurationException | SAXException | IOException ex) {
      System.err.println(ex.getMessage());
    }
  }

  public static StringBuilder getTextContentByTagName(Document document, String tagName) {
    NodeList nodeList = document.getElementsByTagName(tagName);
    StringBuilder content = new StringBuilder();

    if (nodeList.getLength() == SINGLE_ELEMENT) {
      return content.append(nodeList.item(ZERO_INDEX).getTextContent());
    } else if (nodeList.getLength() > SINGLE_ELEMENT) {
      for (int i = 0; i < nodeList.getLength(); i++) {
        content.append(nodeList.item(i).getTextContent());
        content.append("\n");
      }
      return content;
    }
    return null;
  }
}
