package com.shishodia.mvc.controller;

import com.shishodia.mvc.dao.*;
import com.shishodia.mvc.model.User;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/FindAllUsers")
public class FindAllUsers extends HttpServlet {
  @Override
  protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
    res.setContentType("text/html");
    PrintWriter out = res.getWriter();

    out.println("<html>");
    out.println("<head>");
    out.println("<title>All Users</title>");
    out.println("<link rel='stylesheet' type='text/css' href='CSS/findall.css'>");
    out.println("</head>");
    out.println("<body>");

    try {
      UserDao dao = new UserDaoImpl();
      List<User> list = dao.findAllUsers();
      out.println("<h3>All Users</h3>");
      out.println("<table border='1'><tr><th>UserName</th><th>Password</th></tr>");
      for (User u : list) {
        out.println("<tr><td>" + u.getUserName() + "</td><td>" + u.getUserPassword() + "</td></tr>");
      }
      out.println("</table>");
      out.println("<a href='menu.html'>Back to Menu</a>");
    } catch (Exception e) {
      e.printStackTrace();
      out.println("<h3>Error occurred.</h3>");
    }

    out.println("</body>");
    out.println("</html>");
  }
}
