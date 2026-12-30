package com.bean;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

@WebServlet("/UpdateServlet")
public class UpdateServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    public UpdateServlet() {
        super();
    }
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.sendRedirect("Update.html");
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		String id = request.getParameter("empid");
		String name =request.getParameter("emp_name");
		String email = request.getParameter("email");
		String dept = request.getParameter("dept");
		String salary = request.getParameter("salary");
		
        String url = "jdbc:mysql://localhost:3306/companyDB";
        String username = "root";
        String password = "1234";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, username, password);
            String sql = "update students set name=(?),email=(?),department=(?),salary=(?) where id=(?)";
            PreparedStatement ps = con.prepareStatement(sql);   
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3,dept);
            ps.setInt(4, Integer.parseInt(salary));
         
            ps.setInt(5, Integer.parseInt(id));
         int res=   ps.executeUpdate();
            if(res>0) {
            out.println("<h2>Student Updated Successfully!</h2>");
        } else {
            out.println("<h2>Student ID Not Found!</h2>");	
	}
        }
        	catch(Exception e) {
        	    e.printStackTrace();
        	    out.println("Error: " + e.getMessage());
        	}
	}    
	}