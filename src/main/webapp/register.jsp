<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>

    <title>Register</title>

    <link rel="stylesheet" type="text/css" href="Style.css">

</head>

<body>

<div class="container">

    <h1>AI Email Writer</h1>

    <h2 style="text-align:center; color:#555;">
        Register
    </h2>

    <form action="register" method="post">

        <label>Full Name</label>

        <input type="text"
               name="name"
               placeholder="Enter your full name"
               required>

        <label>Email</label>

        <input type="email"
               name="email"
               placeholder="Enter your email"
               required>

        <label>Password</label>

        <input type="password"
               name="password"
               placeholder="Create password"
               required>

        <label>Confirm Password</label>

        <input type="password"
               name="confirmPassword"
               placeholder="Confirm password"
               required>

        <button type="submit">
            Register
        </button>

    </form>

    <br>

    <p style="text-align:center;">

        Already have an account?

        <a href="login.jsp">
            Login Here
        </a>

    </p>

</div>

</body>
</html>