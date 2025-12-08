package com.moiseyev.homework28.servlet;

import com.moiseyev.homework28.repository.RequestRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.LinkedHashMap;

@WebServlet("/save-request")
public class SaveRequestServlet extends HttpServlet {
  RequestRepository requestRepository = RequestRepository.getRequestRepository();

  @Override
  protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    getServletContext().getRequestDispatcher("/WEB-INF/pages/save-request.jsp").forward(req, resp);
  }

  @Override
  protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    Timestamp requestDate = Timestamp.from(Instant.now());
    String applicantName = req.getParameter("applicant-name");
    String descriptionOfRequest = req.getParameter("request-description");
    LinkedHashMap<Timestamp, String> applicationData = new LinkedHashMap<>();
    applicationData.put(requestDate, descriptionOfRequest);

    if (!applicantName.isBlank() && !descriptionOfRequest.isBlank()) {
      requestRepository.addRequestIntoRequestRepository(applicantName, applicationData);
      getServletContext().setAttribute("applicantName", applicantName);
      getServletContext().setAttribute("descriptionOfRequest", descriptionOfRequest);
      getServletContext().setAttribute("requestDate", requestDate);
      getServletContext().setAttribute("requestList", requestRepository.getRequestList());
      getServletContext().getRequestDispatcher("/WEB-INF/pages/successful-operation.jsp").forward(req, resp);
    } else {
      getServletContext().getRequestDispatcher("/WEB-INF/pages/save-request.jsp").forward(req, resp);
    }
  }
}
