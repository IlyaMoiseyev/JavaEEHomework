package com.moiseyev.homework24.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

import java.io.Writer;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

@WebServlet("/washington")
public class WashingtonTimeServlet extends HttpServlet {
  @Override
  protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    resp.setContentType("text/html;charset=UTF-8");
    ZoneId washingtonId = ZoneId.of("America/New_York");
    LocalTime timeInWashington = LocalTime.parse(LocalTime
            .now(washingtonId)
            .format(DateTimeFormatter.ofPattern("HH:mm:ss")));
    Writer writer = resp.getWriter();
    writer.write("<h1>Time in Washington: " + timeInWashington + "</h1>");
    writer.close();
  }
}
