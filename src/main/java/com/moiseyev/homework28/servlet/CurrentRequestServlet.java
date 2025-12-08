package com.moiseyev.homework28.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.LinkedHashMap;

@WebServlet("/current-request")
public class CurrentRequestServlet extends HttpServlet {
  @Override
  protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    LinkedHashMap<String, LinkedHashMap<Timestamp, String>> requestMap =
            (LinkedHashMap<String, LinkedHashMap<Timestamp, String>>) getServletContext()
                    .getAttribute("requestList");

    if (requestMap == null) {
      req.setAttribute("availabilityOfApplications", "There are no current applications!");
    }
    req.getRequestDispatcher("/WEB-INF/pages/current-requests.jsp").forward(req, resp);
  }
}
