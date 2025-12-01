package com.moiseyev.homework25.servlet;

import com.moiseyev.homework25.service.DirectoryExistenceChecker;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

import java.io.File;
import java.io.IOException;

@WebServlet("/load-book")
@MultipartConfig(fileSizeThreshold = 1024 * 1024, maxFileSize = 1024 * 1024 * 10)
public class UploadBookServlet extends HttpServlet {
  @Override
  protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    try {
      Part part = req.getPart("file");
      String appPath = req.getServletContext().getRealPath("/");
      File uploadedDirectory = new File(appPath, "uploads");
      DirectoryExistenceChecker.checkingDirectoryExistence(uploadedDirectory.getPath());
      String fileName = part.getSubmittedFileName();
      part.write(uploadedDirectory + "/" + fileName);
      getServletContext().getRequestDispatcher("/WEB-INF/html/success-upload-page.html").forward(req, resp);
    } catch (Exception ex) {
      System.err.println(ex.getMessage());
    }
  }
}
