package org.jsp;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/delete")
public class DeleteServlet extends HttpServlet {

 @Override
 protected void doGet(HttpServletRequest req, HttpServletResponse resp)
 throws ServletException, IOException {

  String email = req.getParameter("email");

  try{

   Class.forName("com.mysql.cj.jdbc.Driver");

   Connection con = DriverManager.getConnection(
   "jdbc:mysql://localhost:3306/LoginSingup","root","shankar");

   PreparedStatement ps = con.prepareStatement(
   "delete from sample where email=?");

   ps.setString(1,email);

   int rows = ps.executeUpdate();

   if(rows > 0){
    System.out.println("Record Deleted Successfully");
   }

   // Redirect back to display page
   resp.sendRedirect("displayAll");

  }
  catch(Exception e){
   e.printStackTrace();
  }
 }
}