<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>

    <title>Email History</title>

    <link rel="stylesheet"
          type="text/css"
          href="Style.css">

</head>

<body>

<div class="container">

    <h1>Email History</h1>

    <%= request.getAttribute("historyHtml") %>

    <br>

    <div style="text-align:center;">

        <a href="index.jsp">
            Back To Dashboard
        </a>

        <br><br>

        <a href="login.jsp">
            Logout
        </a>

    </div>

</div>

</body>
</html>