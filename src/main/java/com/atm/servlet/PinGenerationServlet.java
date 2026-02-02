package com.atm.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.time.LocalDate;
import java.util.InputMismatchException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class PinGenerationServlet extends HttpServlet {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request,HttpServletResponse response) 
			throws IOException,ServletException
			{
				response.setContentType("text/html");
				
				String cardNumber = request.getParameter("card_number");
				int password = Integer.parseInt(request.getParameter("pwd"));
				
				LocalDate today = LocalDate.now();
		        LocalDate date = today.plusYears(5);
		        String qry = "INSERT INTO atm_user VALUES(?,?,?,?)";
		        try (Connection con = DbConnector.getCon();
		                PreparedStatement ps = con.prepareStatement(qry)) {
		            ps.setString(1, cardNumber);
		            ps.setInt(2, password);
		            ps.setDate(3, Date.valueOf(date));
					ps.setLong(4,0);

		            int rows = ps.executeUpdate();

					if(rows > 0)
					{
						RequestDispatcher rd = request.getRequestDispatcher("PinGenerationSucess.html");
						rd.forward(request, response);
						return;
					}
					else
					{
						request.setAttribute("error","Account Creation Fails. Create again");
						RequestDispatcher rd = request.getRequestDispatcher("PinGenetation.jsp");
						rd.forward(request, response);
						return;
			
					}
		        } 
		        catch(InputMismatchException e)
				{
					e.printStackTrace();
				}
		        catch (Exception e) {
		        	e.printStackTrace();
		        }
			}
}

