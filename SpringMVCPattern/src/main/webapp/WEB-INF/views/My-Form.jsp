<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Contact Us</title>
</head>
<body>
    <h1>Contact Us</h1>

    <div class="form-container">
        <form action="submitForm" method="post">
            <label for="name">Full Name:</label><br>
            <input type="text" id="name" name="name" required><br><br>

            <label for="email">Email Address:</label><br>
            <input type="email" id="email" name="email" required><br><br>

            <label for="phno">Mobile No.:</label><br>
            <input type="tel" id="phno" name="phno" required><br><br>

            <button type="submit">Submit</button>
        </form>
    </div>
</body>
</html>
