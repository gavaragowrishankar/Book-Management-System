package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/SignUp")
public class Signup extends HttpServlet {

 @Override
 protected void doGet(HttpServletRequest req, HttpServletResponse resp)
 throws ServletException, IOException {

  resp.setContentType("text/html");
  PrintWriter out = resp.getWriter();

  String name = req.getParameter("name");
  String email = req.getParameter("email");
  String password = req.getParameter("password");

  try {

   Class.forName("com.mysql.cj.jdbc.Driver");

   Connection con = DriverManager.getConnection(
   "jdbc:mysql://localhost:3306/LoginSingup","root","shankar");

   PreparedStatement ps = con.prepareStatement(
   "insert into sample(name,email,password) values(?,?,?)");

   ps.setString(1,name);
   ps.setString(2,email);
   ps.setString(3,password);

   int rows = ps.executeUpdate();

   if(rows > 0){

    out.println("<h3>User Registered Successfully</h3>");

    RequestDispatcher rd = req.getRequestDispatcher("Login.html");
    rd.include(req, resp);

   }

  } catch(Exception e){
   e.printStackTrace();
  }
 }
}