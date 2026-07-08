package com.model;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.conn.JdbcConnection;

public class Loginservlet extends HttpServlet{

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
		
		String un = req.getParameter("username");
		String pass = req.getParameter("password");
		
		
		System.out.println("username:- "+un);
		System.out.println("password:- "+pass);
	
	   Connection con = JdbcConnection.getconnection();
       try {
           String sql = "SELECT * FROM students WHERE username=? AND password=?";
           PreparedStatement ps = con.prepareStatement(sql);
           ps.setString(1, un);
           ps.setString(2, pass);
           ResultSet rs = ps.executeQuery();

           if (rs.next()) {
               // Login successful
               HttpSession session = req.getSession();
               session.setAttribute("username", un);
               resp.sendRedirect("Home.jsp");
           } else {
               resp.getWriter().println("Invalid username or password.");
           }

       } catch (Exception e) {
           e.printStackTrace();
           resp.getWriter().println("Error: " + e.getMessage());
       }
   }
}
