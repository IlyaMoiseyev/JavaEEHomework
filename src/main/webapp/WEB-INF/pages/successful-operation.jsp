<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<html>
<head>
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet"
        integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
  <link rel="stylesheet" href="../../css/style.css"/>
  <title>Success!</title>
</head>
<body>
<div class="container">
  <h1>Successful operation!</h1>
  <div class="container-success">
    <div class="accordion" id="accordionExample">
      <div class="accordion-item">
        <h2 class="accordion-header" id="heading">
          <button class="accordion-button" type="button" data-bs-toggle="collapse"
                  data-bs-target="#collapse" aria-expanded="false"
                  aria-controls="collapse">
            Applicant's name:&nbsp;<b>${applicantName}</b>
          </button>
        </h2>
        <div id="collapse" class="accordion-collapse collapse"
             aria-labelledby="heading" data-bs-parent="#accordionExample">
          <div class="accordion-body">
            <p>
              <strong>
                <fmt:formatDate value="${requestDate}" pattern="dd.MM.yyyy HH:mm:ss"/>
              </strong>
              <br><i>Problem description:</i><br>${descriptionOfRequest}
            </p>
          </div>
        </div>
      </div>
    </div>
    <a href="/save-request" class="btn">To main page</a>
  </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"
        integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI"
        crossorigin="anonymous"></script>
</body>
</html>
