package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/homepage")
public class HomePage extends HttpServlet {

 @Override
 protected void doGet(HttpServletRequest req, HttpServletResponse resp)
 throws ServletException, IOException {

  resp.setContentType("text/html");

  PrintWriter out = resp.getWriter();
   HttpSession ses=req.getSession();
   String name=(String)ses.getAttribute("name");
//  String name = (String) req.getAttribute("name");

  out.println("<html>");
  out.println("<body>");

  out.println("<h1>Welcome To HomePage " + name + "</h1>");

  out.println("<br>");

  out.println("<form action='addBook' method='get'>");
  out.println("<button type='submit'>Add Book</button>");
  out.println("</form>");

  out.println("<br>");

  out.println("<form action='displayAll' method='get'>");
  out.println("<button type='submit'>Display All</button>");
  out.println("</form>");

  out.println("<br>");

  out.println("<form action='Logout' method='get'>");
  out.println("<button type='submit'>Logout</button>");
  out.println("</form>");

  out.println("</body>");
  out.println("</html>");
 }
}