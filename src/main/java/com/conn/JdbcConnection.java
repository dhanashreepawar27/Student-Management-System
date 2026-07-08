package com.conn;

import java.sql.Connection;
import java.sql.DriverManager;

public class JdbcConnection {
	

	public static Connection getconnection()
	{
		Connection con = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			 con = DriverManager.getConnection("jdbc:mysql://localhost:3306/stu_servlet", "root", "root");
				
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return con;
		
	}

}
