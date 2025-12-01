package com.moiseyev.homework25.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@WebServlet("/book")
public class DownloadBookServlet extends HttpServlet {
  private File directory;

  @Override
  public void init() throws ServletException {
    directory = new File(getServletContext().getRealPath("/") + "uploads");
  }

  @Override
  protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    String nameOfFile = req.getParameter("file");
    if (nameOfFile != null) {
      downloadFile(nameOfFile, resp);
      return;
    }

    resp.setContentType("text/html;charset=UTF-8");
    PrintWriter writer = resp.getWriter();
    writer.write("<!DOCTYPE html>");
    writer.write("<html>");
    writer.write("<head>");
    writer.write("<title>Download Book</title>");
    writer.write("<link rel=\"stylesheet\" href=\"css/style.css\"/>");
    writer.write("</head>");
    writer.write("<body>");
    writer.write("<h1>Homework 25</h1>");
    writer.write("<h2>Список книг:</h2>");
    writer.write("<ul>");

    if (directory.exists()) {
      File[] files = directory.listFiles();
      if (files != null) {
        for (File file : files) {
          if (file.isFile()) {
            String fileName = file.getName();
            String encodedName = URLEncoder.encode(fileName, StandardCharsets.UTF_8);
            writer.write("<li>" + fileName
                    + "<a href='" + req.getContextPath()
                    + "/book?file="
                    + encodedName
                    + "' class=\"btn-download\">Скачать</a>"
                    + "</li>");
          }
        }
      }
    } else {
      writer.write("<li>Файлы для скачивания отсутствуют!</li>");
    }
    writer.write("</ul>");
    writer.write("<div class=\"link-container\">");
    writer.write("<a href=\"/index.html\" class=\"btn\">Вернуться на главную страницу</a>");
    writer.write("</div>");
    writer.write("</body>");
    writer.write("</html>");
    writer.close();
  }

  private void downloadFile(String fileName, HttpServletResponse resp) throws ServletException, IOException {
    File file = new File(directory, fileName);
    if (!file.exists()) {
      resp.getWriter().println("File not found!");
      return;
    }

    String encodedFileName = URLEncoder.encode(file.getName(), StandardCharsets.UTF_8);
    resp.setContentType("application/octet-stream");
    resp.setHeader("Content-Disposition",
            "attachment; filename=\"" + encodedFileName + "\"; filename*=UTF-8''" + encodedFileName);

    try (FileInputStream fileInputStream = new FileInputStream(file);
         OutputStream respOutputStream = resp.getOutputStream()) {

      byte[] buffer = new byte[4096];
      int bytesRead;
      while ((bytesRead = fileInputStream.read(buffer)) != -1) {
        respOutputStream.write(buffer, 0, bytesRead);
      }
    } catch (IOException ex) {
      System.err.println(ex.getMessage());
    }
  }
}
