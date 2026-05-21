<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>

    <title>Generated Email</title>

    <link rel="stylesheet"
          type="text/css"
          href="Style.css">

</head>

<body>

<div class="container">

    <h1>Generated Email</h1>

    <div class="result-box">

        <pre>

<%= request.getAttribute("generatedEmail") %>

        </pre>

    </div>

    <br>

    <div style="text-align:center;">

        <a href="index.jsp">
            Generate Another Email
        </a>

        <br><br>

        <a href="history">
            View History
        </a>

    </div>

</div>

</body>
</html>