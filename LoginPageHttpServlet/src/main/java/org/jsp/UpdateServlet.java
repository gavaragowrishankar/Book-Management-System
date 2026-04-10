package org.jsp;

import java.io.IOException;
import java.sql.*;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/update")
public class UpdateServlet extends HttpServlet {

 @Override
 protected void doGet(HttpServletRequest req, HttpServletResponse resp)
 throws ServletException, IOException {

  String email = req.getParameter("email");
  String password = req.getParameter("password");
  String name = req.getParameter("name");

  try{

   Class.forName("com.mysql.cj.jdbc.Driver");

   Connection con = DriverManager.getConnection(
   "jdbc:mysql://localhost:3306/LoginSingup","root","shankar");

   PreparedStatement ps = con.prepareStatement(
   "update sample set password=?,name=? where email=?");

   ps.setString(1,password);
   ps.setString(2,name);
   ps.setString(3,email);

   int rows = ps.executeUpdate();

   if(rows > 0){
    resp.sendRedirect("displayAll");
   }
   else{
    resp.getWriter().println("<h2>User Not Found</h2>");
   }

  }
  catch(Exception e){
   e.printStackTrace();
  }
 }
}