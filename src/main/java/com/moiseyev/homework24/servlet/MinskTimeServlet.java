package com.moiseyev.homework24.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.Writer;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class MinskTimeServlet extends HttpServlet {
  @Override
  protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    resp.setContentType("text/html;charset=UTF-8");
    ZoneId minskId = ZoneId.of("Europe/Minsk");
    LocalTime localTime = LocalTime.now(minskId);
    String timeInMinsk = "Time in Minsk: " + localTime.format(DateTimeFormatter.ofPattern("HH:mm:ss"));
    Writer writer = resp.getWriter();
    writer.write("<h1>" + timeInMinsk + "</h1>");
    writer.close();
  }
}
