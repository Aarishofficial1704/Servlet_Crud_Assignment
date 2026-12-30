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

public class DeleteServlet extends HttpServlet{
	private static final long serialVersionUID = 1L;
		public DeleteServlet() {
			super();
		}
		public static long getSerialversionuid() {
			return serialVersionUID;
		}
		protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
			response.sendRedirect("Delete.html");
		}
		protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
			response.setContentType("text/html");
			PrintWriter out = response.getWriter();
			String id = request.getParameter("emp_id");
			String url = "jdbc:mysql://localhost:3306/trainingDB";
			String username = "root";
			String password = "1234";
			
			try {
				Class.forName("com.mysql.cj.jdbc.Driver");
				Connection con = DriverManager.getConnection(url, username, password);
				String sql = "delete from students where id=(?)";
				PreparedStatement ps=con.prepareStatement(sql);
				ps.setInt(1, Integer.parseInt(id));
				
				int res = ps.executeUpdate();
				if(res>0) {
					out.println("<h2>Record deleted Successfully</h2>");
				}
				else {
					out.println("<h2>Record not available</h2>");
				}
			}
				catch(Exception e) {
					e.getMessage();
				}
		}	
}
