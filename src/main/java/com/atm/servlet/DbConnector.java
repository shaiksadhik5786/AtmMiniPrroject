package com.atm.servlet;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnector {
	
	public static Connection getCon() throws SQLException {
    	try {
            Class.forName("oracle.jdbc.driver.OracleDriver"); 
            
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    	System.out.println("con returned sucessfully");
    	return DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:XE", "atm", "atm");
    }
}
