package com.model;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.conn.JdbcConnection;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String name = req.getParameter("name");
		String email = req.getParameter("email");
		String num = req.getParameter("num");
		String un = req.getParameter("username");
		String pass = req.getParameter("password");
	
		
//		System.out.println("name:-"+name);
//		System.out.println("email:-"+email);
//		System.out.println("num:-"+num);
//		System.out.println("un:-"+un);
//		System.out.println("pass:-"+pass);
	
		
		
		Connection con = JdbcConnection.getconnection();
		
		String query="insert into students(name, email, mobile, username, password) VALUES (?, ?, ?, ?, ?)";
		try {
			PreparedStatement ps = con.prepareStatement(query); 
			
			ps.setString(1,name);
			ps.setString(2,email);
			ps.setString(3,num);
			ps.setString(4,un);
			ps.setString(5,pass);

			int a = ps.executeUpdate();
			
			if(a>0)
			{
				resp.sendRedirect("Login.jsp");	
			}
			else
			{
				resp.getWriter().println("Registration failed. Try again.");
			}
			
			
	
					
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			 resp.getWriter().println("Error: " + e.getMessage());
        }
		
		
	}

}
