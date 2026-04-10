package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
@WebServlet("/Login")
public class Login extends HttpServlet{
  @Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	  resp.setContentType("text/html");
	  PrintWriter out = resp.getWriter();
	  String email = req.getParameter("email");
	  String password = req.getParameter("password");
	  out.println("<html>");
	  out.println("<body>");
	  
	  
	  try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/LoginSingup","root","shankar");
		PreparedStatement ps=con.prepareStatement("Select name,password from sample where email=?");
		ps.setString(1, email);
		ResultSet rs=ps.executeQuery();
		if (rs.next()) {
			String userDb=rs.getString("password");
			if (userDb.equals(password)) {
				out.println("<h3>Login Sucessfully...</h3>");
				
				
				RequestDispatcher dis=req.getRequestDispatcher("homepage");//Internal Resource
				HttpSession ses=req.getSession();
				ses.setAttribute("name", rs.getString("name"));
				ses.setAttribute("password", userDb);
				ses.setAttribute("email", email);
				
//				String name=rs.getString("name");
//				req.setAttribute("name", name);
				
				dis.forward(req, resp);
//				resp.sendRedirect("homepage");  //Both Internal and External Resource
				
			} else {
				RequestDispatcher dis=req.getRequestDispatcher("Login.html");
                 out.println("<h3>Wrong password</h3>");
                 dis.include(req, resp);
			}
		} else {
			RequestDispatcher dis=req.getRequestDispatcher("SignUp.html");
         out.println("<h3>Wrong Email..</h3>");
         dis.include(req, resp);
		}
		
		
	  } catch (ClassNotFoundException | SQLException e) {
		
		e.printStackTrace();
	  }
	  out.println("</body>");
	  out.println("</html>");
}
}
