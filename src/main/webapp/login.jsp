<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>ATM Options</title>
  <style>
    body {
      font-family: Arial, sans-serif;
      background: linear-gradient(135deg, #2c3e50, #3498db);
      display: flex;
      justify-content: center;
      align-items: center;
      height: 100vh;
      margin: 0;
    }

    .atm-container {
      background: #fff;
      padding: 30px;
      border-radius: 12px;
      box-shadow: 0 8px 16px rgba(0,0,0,0.2);
      text-align: center;
      width: 300px;
    }

    .atm-container h2 {
      margin-bottom: 20px;
      color: #2c3e50;
    }

    .atm-option {
      display: block;
      width: 100%;
      padding: 12px;
      margin: 10px 0;
      font-size: 16px;
      font-weight: bold;
      text-align: center;
      text-decoration: none;
      color: #fff;
      background: #3498db;
      border-radius: 8px;
      transition: background 0.3s ease;
    }

    .atm-option:hover {
      background: #2980b9;
    }
  </style>
</head>
<body>
	<div class="atm-container">
    <h2>ATM Options</h2>
    <!-- Each link maps to its servlet -->
    <a href="Withdrawal.jsp" class="atm-option">Withdrawal</a>
    <a href="Deposit" class="atm-option">Deposit</a>
    <a href="CheckBalance.jsp" class="atm-option">Balance</a>
    <a href="PinGenerationServlet" class="atm-option">PIN Generation</a>
  </div>
</body>
</html>