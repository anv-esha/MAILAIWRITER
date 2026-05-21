<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>

    <title>AI Email Writer</title>

    <link rel="stylesheet" type="text/css" href="Style.css">

</head>

<body>

<div class="container">

    <h1>AI Email Writer</h1>

    <form action="generate-email" method="post">

        <label>Purpose</label>

        <input type="text"
               name="purpose"
               placeholder="Example: Internship Request"
               required>

        <label>Tone</label>

        <select name="tone">

            <option>Formal</option>
            <option>Friendly</option>
            <option>Professional</option>
            <option>Casual</option>

        </select>

        <label>Additional Message</label>

        <textarea
                name="message"
                rows="5"
                placeholder="Enter extra details...">
        </textarea>

        <button type="submit">
            Generate Email
        </button>

    </form>

    <br>

    <div style="text-align:center;">

        <a href="history">
            View History
        </a>

        <br><br>

        <a href="login.jsp">
            Logout
        </a>

    </div>

</div>

</body>
</html>