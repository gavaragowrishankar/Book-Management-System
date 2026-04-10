package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/displayAll")
public class DisplayAll extends HttpServlet {

 @Override
 protected void doGet(HttpServletRequest req, HttpServletResponse resp)
 throws ServletException, IOException {

  resp.setContentType("text/html");

  PrintWriter out = resp.getWriter();

  out.println("<html>");
  out.println("<body>");

  try {

   Class.forName("com.mysql.cj.jdbc.Driver");

   Connection con = DriverManager.getConnection(
   "jdbc:mysql://localhost:3306/LoginSingup","root","shankar");

   PreparedStatement ps = con.prepareStatement("select * from sample");

   ResultSet rs = ps.executeQuery();

   out.println("<h2>User Records</h2>");

   out.println("<table border='1'>");

   out.println("<tr>");
   out.println("<th>No</th>");
   out.println("<th>Name</th>");
   out.println("<th>Email</th>");
   out.println("<th>Password</th>");
   out.println("<th>Update</th>");
   out.println("<th>Delete</th>");
   out.println("</tr>");

   int i = 1;

   while(rs.next()) {

    String name = rs.getString("name");
    String email = rs.getString("email");

    out.println("<tr>");

    out.println("<td>"+i+"</td>");
    out.println("<td>"+name+"</td>");
    out.println("<td>"+email+"</td>");
    out.println("<td>******</td>");

    out.println("<td><a href='update.html?email="+email+"'>Update</a></td>");

    out.println("<td><a href='delete?email="+email+"'>Delete</a></td>");

    out.println("</tr>");

    i++;
   }

   out.println("</table>");

   out.println("<br>");

   out.println("<form action='homepage' method='get'>");
   out.println("<button>HomePage</button>");
   out.println("</form>");

  }
  catch(Exception e){
   e.printStackTrace();
  }

  out.println("</body>");
  out.println("</html>");
 }
}