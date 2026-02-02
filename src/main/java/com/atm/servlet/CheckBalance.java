package com.atm.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class CheckBalance extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("text/html");

        String cardNumber = request.getParameter("card_number");
        String pwd = request.getParameter("pwd");

        if (cardNumber == null || pwd == null) {
            request.setAttribute("error", "Missing parameters: card_number or pwd");
            RequestDispatcher rd = request.getRequestDispatcher("login.jsp");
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
                    request.setAttribute("balance",dbBalance);
                    RequestDispatcher rd = request.getRequestDispatcher("DisplayBalance.jsp");
                    rd.forward(request, response);
                } else {
                    request.setAttribute("error", "Invalid Password");
                    RequestDispatcher rd = request.getRequestDispatcher("CheckBalance.jsp");
                    rd.forward(request, response);
                }
            } else {
                request.setAttribute("error", "Card not found");
                RequestDispatcher rd = request.getRequestDispatcher("CheckBalance.jsp");
                rd.forward(request, response);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            request.setAttribute("error", "Database error occurred.");
            RequestDispatcher rd = request.getRequestDispatcher("error.jsp");
            rd.forward(request, response);
        }
    }
}
