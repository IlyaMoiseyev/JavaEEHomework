package com.moiseyev.homework24.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.Writer;

@WebServlet("/age-checker")
public class AgeVerificationServlet extends HttpServlet {
  @Override
  protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    int userAge = Integer.parseInt(req.getParameter("age"));
    String result;

    if (userAge < 18) {
      result = "You is so young!";
    } else {
      result = "Is adult!";
    }
    Writer writer = resp.getWriter();
    writer.write("<h1>Verification result: " + result + "</h1>");
    writer.close();
  }
}
