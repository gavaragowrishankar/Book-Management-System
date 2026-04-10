package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/addBook")
public class AddBook extends HttpServlet {

 @Override
 protected void doGet(HttpServletRequest req, HttpServletResponse resp)
 throws ServletException, IOException {

  resp.setContentType("text/html");

  PrintWriter out = resp.getWriter();

  out.println("<html>");
  out.println("<body>");

  out.println("<h2>Add Book</h2>");

  out.println("<form action='addBookDB' method='get'>");

  out.println("Id:");
  out.println("<input type='number' name='id'>");
  out.println("<br><br>");

  out.println("Author:");
  out.println("<input type='text' name='author'>");
  out.println("<br><br>");

  out.println("Price:");
  out.println("<input type='number' name='price'>");
  out.println("<br><br>");

  out.println("<button type='submit'>Add Book</button>");

  out.println("</form>");

  out.println("<br>");

  out.println("<form action='homepage' method='get'>");
  out.println("<button type='submit'>HomePage</button>");
  out.println("</form>");

  out.println("</body>");
  out.println("</html>");
 }
}