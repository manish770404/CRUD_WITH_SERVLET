package com.shishodia.mvc.controller;

import com.shishodia.mvc.dao.*;
import com.shishodia.mvc.model.User;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/FindUser")
public class FindUser extends HttpServlet {
  @Override
  protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
    res.setContentType("text/html");
    PrintWriter out = res.getWriter();
    String name = req.getParameter("userName");

    try {
      UserDao dao = new UserDaoImpl();
      User u = dao.findUser(name);
      if (u != null) {
        out.println("<h3>User Found</h3>");
        out.println("UserName: " + u.getUserName() + "<br>");
        out.println("Password: " + u.getUserPassword() + "<br>");
      } else {
        out.println("<h3>User not found.</h3>");
      }
      out.println("<a href='menu.html'>Back to Menu</a>");
    } catch (Exception e) {
      e.printStackTrace(); out.println("<h3>Error occurred.</h3>");
    }
  }
}
