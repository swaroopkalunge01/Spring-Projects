<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1>hello</h1>
<form action="validate" method="post">
        <div class="form-content">
            <h1>RAS System</h1>
            <img src="images/restro logo.avif" alt="Hotel Logo">
            <!-- <h1>Hotel Management System</h1> -->
        </div>
        <div class="form-content">
            <label for="username">Username:</label>
            <input type="text" id="username" name="username" placeholder="enter the username" required><br><br>
            <label for="password">Password:</label>
            <input type="password" id="password" name="password" placeholder="enter password" required><br><br>
            <label for="actor">Actor:</label>
            <select id="actor" name="actor" required>
                <option value="admin">Admin</option>
                <option value="staff">Staff</option>
                <option value="guest">Captain</option>
                <option value="guest">Accountant</option>
                <option value="guest">Store</option>
            </select>
            <button type="button" onclick="validateLogin()">Login</button>
        </div>
    </form>
</body>
</html>