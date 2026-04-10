package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/addBookDB")
public class AddBookDB extends HttpServlet {

 @Override
 protected void doGet(HttpServletRequest req, HttpServletResponse resp)
 throws ServletException, IOException {

  resp.setContentType("text/html");

  int id = Integer.parseInt(req.getParameter("id"));
  String author = req.getParameter("author");
  double price = Double.parseDouble(req.getParameter("price"));

  PrintWriter out = resp.getWriter();

  out.println("<html>");
  out.println("<body>");

  try {

   Class.forName("com.mysql.cj.jdbc.Driver");

   Connection con = DriverManager.getConnection(
   "jdbc:mysql://localhost:3306/userdb","root","shankar");

   PreparedStatement ps = con.prepareStatement(
   "insert into books(id,author,price) values(?,?,?)");

   ps.setInt(1,id);
   ps.setString(2,author);
   ps.setDouble(3,price);

   int rows = ps.executeUpdate();

   if(rows > 0){

    out.println("<h3>Book Added Successfully</h3>");

    RequestDispatcher rd = req.getRequestDispatcher("addBook");
    rd.include(req, resp);
   }

  } catch(Exception e){
   e.printStackTrace();
  }

  out.println("</body>");
  out.println("</html>");
 }
}