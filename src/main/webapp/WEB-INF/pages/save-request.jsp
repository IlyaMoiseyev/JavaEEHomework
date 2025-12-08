<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
  <title>Homework 28</title>
  <link rel="stylesheet" href="../../css/style.css"/>
</head>
<body>
<div class="container">
  <h1>Homework 28</h1>
  <form class="request-form" action="save-request" method="post">
    <h2>Request Submission Service</h2>
    <div class="form-row">
      <label class="row-title" for="applicant-name">Applicant information</label>
      <input type="text" id="applicant-name" name="applicant-name" placeholder="Please enter your full name">
    </div>
    <div class="form-row">
      <label class="row-title" for="request-text">Description of problem</label>
      <textarea id="request-text"
                name="request-description"
                rows="6"
                placeholder="Enter a detailed description of the problem"></textarea>
    </div>
    <button type="submit" class="send-button">Send</button>
    <a href="/current-request" class="btn">Viewing current problems</a>
  </form>
</div>
</body>
</html>
