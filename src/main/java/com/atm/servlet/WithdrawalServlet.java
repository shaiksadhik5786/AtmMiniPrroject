package com.atm.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class WithdrawalServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {

        response.setContentType("text/html");

        String cardNumber = request.getParameter("card_number");
        String pwd = request.getParameter("pwd");
        String amt = request.getParameter("amount");

        long amount;
        try {
            amount = Long.parseLong(amt);
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Invalid amount entered.");
            RequestDispatcher rd = request.getRequestDispatcher("Withdrawal.jsp");
            rd.forward(request, response);
            return;
        }

        String qry = "SELECT password, balance FROM atm_user WHERE card_number = ?";

        try (Connection con = DbConnector.getCon();
             PreparedStatement ps = con.prepareStatement(qry)) {

            ps.setString(1, cardNumber);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String dbPassword = rs.getString("password");
                long dbBalance = rs.getLong("balance");

                if (pwd.equals(dbPassword)) {
                    // Validation checks
                    if (amount < 500) {
                        request.setAttribute("error", "Minimum withdrawal amount is 500.");
                        RequestDispatcher rd = request.getRequestDispatcher("Withdrawal.jsp");
                        rd.forward(request, response);
                        return;
                    }
                    if (amount > 20000) {
                        request.setAttribute("error", "Maximum withdrawal amount is 20000.");
                        RequestDispatcher rd = request.getRequestDispatcher("Withdrawal.jsp");
                        rd.forward(request, response);
                        return;
                    }
                    if (amount > dbBalance) {
                        request.setAttribute("error", "Insufficient balance!");
                        RequestDispatcher rd = request.getRequestDispatcher("Withdrawal.jsp");
                        rd.include(request, response);
                        return;
                    }

                    // Update balance
                    long updateBalance = dbBalance - amount;
                    String updateQry = "UPDATE atm_user SET balance = ? WHERE card_number = ? AND password = ?";

                    try (PreparedStatement p = con.prepareStatement(updateQry)) {
                        p.setLong(1, updateBalance);
                        p.setString(2, cardNumber);
                        p.setString(3, dbPassword);

                        int rows = p.executeUpdate();
                        if (rows > 0) {
                            RequestDispatcher rd = request.getRequestDispatcher("WithdrawalSucess.html");
                            rd.forward(request, response);
                        } else {
                            request.setAttribute("error", "Withdrawal failed. Please try again.");
                            RequestDispatcher rd = request.getRequestDispatcher("Withdrawal.jsp");
                            rd.include(request, response);
                        }
                    }
                } else {
                    request.setAttribute("error", "Invalid password.");
                    RequestDispatcher rd = request.getRequestDispatcher("Withdrawal.jsp");
                    rd.include(request, response);
                }
            } else {
                request.setAttribute("error", "Card number not found.");
                RequestDispatcher rd = request.getRequestDispatcher("Withdrawal.jsp");
                rd.include(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Database error occurred.");
            RequestDispatcher rd = request.getRequestDispatcher("Withdrawal.jsp");
            rd.forward(request, response);
        }
    }
}
