<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>ATM Form</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background: linear-gradient(135deg, #74ebd5 0%, #9face6 100%);
        display: flex;
        justify-content: center;
        align-items: center;
        height: 100vh;
        margin: 0;
    }

    .form-container {
        background: #fff;
        padding: 30px;
        border-radius: 12px;
        box-shadow: 0 8px 16px rgba(0,0,0,0.2);
        width: 340px;
    }

    h2 {
        text-align: center;
        color: #333;
        margin-bottom: 20px;
        font-size: 22px;
    }

    .error {
        color: red;
        font-weight: bold;
        text-align: center;
        margin-bottom: 15px;
    }

    label {
        display: block;
        margin-bottom: 6px;
        font-weight: bold;
        color: #444;
    }

    /* Apply same style to text, number, and password inputs */
    input[type="text"],
    input[type="number"],
    input[type="password"] {
        width: 100%;
        padding: 10px;
        margin-bottom: 18px;
        border: 1px solid #ccc;
        border-radius: 6px;
        transition: border-color 0.3s ease;
        font-size: 14px;
    }

    input[type="text"]:focus,
    input[type="number"]:focus,
    input[type="password"]:focus {
        border-color: #6a5acd;
        outline: none;
        box-shadow: 0 0 5px rgba(106, 90, 205, 0.5);
    }

    input[type="submit"] {
        width: 100%;
        padding: 12px;
        background: #6a5acd;
        color: #fff;
        border: none;
        border-radius: 6px;
        font-size: 16px;
        cursor: pointer;
        transition: background 0.3s ease;
    }

    input[type="submit"]:hover {
        background: #483d8b;
    }
</style>
</head>
<body>
    <div class="form-container">
        <h2>Enter Number, PIN and Amount</h2>

        <!-- Error message -->
        <div class="error">${error}</div>

        <!-- Form -->
        <form action="WithdrawalServlet" method="post">
            <label for="card_number">Card Number:</label>
            <input type="number" name="card_number" required>

            <label for="pwd">PIN:</label>
            <!-- Restrict to 4 digits -->
            <input type="password" name="pwd" maxlength="4" pattern="\d{4}"
                   required title="PIN must be exactly 4 digits">

            <label for="amount">Amount:</label>
            <input type="number" name="amount" min="1" required>

            <input type="submit" value="Submit">
        </form>
    </div>
</body>
</html>