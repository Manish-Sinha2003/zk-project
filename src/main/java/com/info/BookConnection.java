package com.info;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class BookConnection {
	
	private static Connection con;
	
	private BookConnection() {
		
	}
	
	public static Connection getConnection() throws SQLException, ClassNotFoundException {
		if(con==null || con.isClosed()) {
		Class.forName("com.mysql.cj.jdbc.Driver");
		con=DriverManager.getConnection("jdbc:mysql://localhost:3306/BookStore",
    			"root",
    			"root123");
		}
		return con;
	}
	
	public static void main(String[] args) throws SQLException, ClassNotFoundException {
		getConnection();
	}
}
