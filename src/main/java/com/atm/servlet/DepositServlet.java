package com.atm.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.InputMismatchException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class DepositServlet extends HttpServlet {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {

		response.setContentType("text/html");

        String cardNumber = request.getParameter("card_number");
        int password = Integer.parseInt(request.getParameter("pwd"));
        long amount = Long.parseLong(request.getParameter("amount"));
		
		String qry = "SELECT password, balance FROM atm_user WHERE card_number = ?";
		
		try(Connection con = DbConnector.getCon();
	             PreparedStatement ps = con.prepareStatement(qry))
		{
			ps.setString(1, cardNumber);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				int dbPassword = rs.getInt("password");
				long dbBalance = rs.getLong("balance");

				if (dbPassword == password) 
				{
					if(amount<500)
					{
						request.setAttribute("error","minimum Amount to deposite : 500 rs");
						RequestDispatcher rd = request.getRequestDispatcher("Deposit.jsp");
                        rd.forward(request, response);
						return;
					}
					if(amount>20000)
					{
						request.setAttribute("error","maximum Amount to deposite : 20000 rs");
						RequestDispatcher rd = request.getRequestDispatcher("Deposite.jsp");
                        rd.forward(request, response);
						return;
					}

					long updateBalance = dbBalance+amount;
					String updateQry = "UPDATE atm_user SET balance = ? WHERE card_number = ? AND password = ?";
					PreparedStatement p = con.prepareStatement(updateQry);
                    p.setLong(1, updateBalance);
                    p.setString(2, cardNumber);
                    p.setInt(3, password);


					int rows = p.executeUpdate();
					if (rows > 0) 
					{
						RequestDispatcher rd = request.getRequestDispatcher("DepositSucess.html");
                        rd.forward(request, response);
					} 
					else 
					{
						request.setAttribute("error","deposite Failed");
						RequestDispatcher rd = request.getRequestDispatcher("Deposit.jsp");
                        rd.forward(request, response);
						return;
					}
				} 
				else 
				{
					request.setAttribute("error","Invalid password");
					RequestDispatcher rd = request.getRequestDispatcher("Deposit.jsp");
                    rd.forward(request, response);
					return;
				}
			} 
			else 
			{
				request.setAttribute("error","Card number not found");
				RequestDispatcher rd = request.getRequestDispatcher("Deposit.jsp");
                rd.forward(request, response);
				return;
			}

		}
		catch(InputMismatchException e)
		{
			e.printStackTrace();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}

