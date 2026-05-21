<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>

    <title>Login</title>

    <link rel="stylesheet" type="text/css" href="Style.css">

</head>

<body>

<div class="container">

    <h1>AI Email Writer</h1>

    <h2 style="text-align:center; color:#555;">
        Login
    </h2>

    <form action="login" method="post">

        <label>Email</label>

        <input type="email"
               name="email"
               placeholder="Enter your email"
               required>

        <label>Password</label>

        <input type="password"
               name="password"
               placeholder="Enter your password"
               required>

        <button type="submit">
            Login
        </button>

    </form>

    <br>

    <p style="text-align:center;">

        New User?

        <a href="register.jsp">
            Register Here
        </a>

    </p>

</div>

</body>
</html>