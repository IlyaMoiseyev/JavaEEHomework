package com.moiseyev.homework28.repository;

import java.sql.Timestamp;
import java.util.LinkedHashMap;
import java.util.Map;

public class RequestRepository {
  private static final RequestRepository REQUEST_REPOSITORY = new RequestRepository();

  private final Map<String, LinkedHashMap<Timestamp, String>> requestList;

  private RequestRepository() {
    requestList = new LinkedHashMap<>();
  }

  public static RequestRepository getRequestRepository() {
    return REQUEST_REPOSITORY;
  }

  public Map<String, LinkedHashMap<Timestamp, String>> getRequestList() {
    return requestList;
  }

  public void addRequestIntoRequestRepository(String name, LinkedHashMap<Timestamp, String> description) {
    requestList.put(name, description);
  }
}
