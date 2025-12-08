<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<html>
<head>
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet"
        integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
  <link rel="stylesheet" href="../../css/style.css"/>
  <title>Current Requests</title>
</head>
<body>
<div class="container">
  <h1>Current Requests List</h1>
  <div class="request-list">
    <c:if test="${availabilityOfApplications != null}">
      <h3>${availabilityOfApplications}</h3>
    </c:if>
    <c:forEach items="${requestList}" var="entry" varStatus="status">
      <div class="accordion" id="accordionExample${status.index}">
        <div class="accordion-item">
          <h2 class="accordion-header" id="heading${status.index}">
            <button class="accordion-button" type="button" data-bs-toggle="collapse"
                    data-bs-target="#collapse${status.index}" aria-expanded="false"
                    aria-controls="collapse${status.index}">
              № ${status.index + 1}. Applicant's name:&nbsp;<b>${entry.key}</b>
            </button>
          </h2>
          <div id="collapse${status.index}" class="accordion-collapse collapse"
               aria-labelledby="heading${status.index}" data-bs-parent="#accordionExample${status.index}">
            <div class="accordion-body">
              <c:forEach items="${entry.value}" var="innerEntry">
                <p>
                  <strong>
                    <fmt:formatDate value="${innerEntry.key}" pattern="dd.MM.yyyy HH:mm:ss"/>
                  </strong>
                  <br><i>Problem description:</i><br>${innerEntry.value}
                </p>
              </c:forEach>
            </div>
          </div>
        </div>
      </div>
    </c:forEach>
    <a href="/save-request" class="btn">To main page</a>
  </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"
        integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI"
        crossorigin="anonymous"></script>
</body>
</html>
