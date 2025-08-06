<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<html>
<head>
    <title>Gym Management System</title>
    <link rel="stylesheet" type="text/css" href="style1.css">
</head>
<body>
<div class="container">
    <h1>Gym Management System</h1>
    <div>
        <img src="images/GymManagementSystem.png" alt="Gym Mangement Image">
        <form action="login" method="post">
            <input type="hidden" name="action" value="login"/>
            <label for="username">Username:</label>
            <input type="text" id="username" name="username" required />
            <label for="password">Password:</label>
            <input type="password" id="password" name="password" required />
            <button type="submit">Login</button>
        </form>
    </div>
</div>
</body>
</html>
