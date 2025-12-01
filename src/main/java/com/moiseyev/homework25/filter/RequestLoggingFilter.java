package com.moiseyev.homework25.filter;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;

import java.io.IOException;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

@WebFilter("/*")
public class RequestLoggingFilter implements Filter {
  @Override
  public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
    LocalTime localTime = LocalTime.parse(LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss")));
    HttpServletRequest req = (HttpServletRequest) request;
    String requestURI = req.getRequestURI();
    System.out.println(localTime + " : " + requestURI);
    chain.doFilter(request, response);
  }
}
