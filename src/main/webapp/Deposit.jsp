<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<style>
        body {
            font-family: Arial, sans-serif;
            background: linear-gradient(135deg, #74ebd5, #ACB6E5);
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
            margin: 0;
        }
        .container {
            background: #fff;
            padding: 30px 40px;
            border-radius: 10px;
            box-shadow: 0 8px 20px rgba(0,0,0,0.2);
            width: 350px;
            text-align: center;
        }
        h2 {
            margin-bottom: 20px;
            color: #333;
        }
        label {
            display: block;
            text-align: left;
            margin-bottom: 8px;
            font-weight: bold;
            color: #555;
        }
        /* Apply same style to text, number, and password inputs */
        input[type="text"],
        input[type="number"],
        input[type="password"] {
            width: 100%;
            padding: 10px;
            margin-bottom: 20px;
            border: 1px solid #ccc;
            border-radius: 6px;
            font-size: 14px;
            transition: border-color 0.3s;
        }
        input[type="text"]:focus,
        input[type="number"]:focus,
        input[type="password"]:focus {
            border-color: #74ebd5;
            outline: none;
        }
        input[type="submit"] {
            background: #74ebd5;
            border: none;
            padding: 12px 20px;
            border-radius: 6px;
            color: #fff;
            font-size: 16px;
            cursor: pointer;
            transition: background 0.3s;
            width: 100%;
        }
        input[type="submit"]:hover {
            background: #4bb3a7;
        }
    </style>
</head>
<body>
    <div class="container">
        <h2>Enter Number and PIN</h2>

        <!-- Error message -->
        <c:if test="${not empty error}">
            <div style="color: red; font-weight: bold; margin-bottom: 15px;">
                ${error}
            </div>
        </c:if>

        <!-- Form -->
        <form action="DepositServlet" method="post">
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