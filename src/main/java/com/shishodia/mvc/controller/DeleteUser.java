package com.shishodia.mvc.controller;

import com.shishodia.mvc.dao.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/DeleteUser")
public class DeleteUser extends HttpServlet {
  @Override
  protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
    res.setContentType("text/html");
    PrintWriter out = res.getWriter();
    String name = req.getParameter("userName");

    try {
      UserDao dao = new UserDaoImpl();
      int rows = dao.deleteUser(name);
      out.println(rows > 0 ? "<h3>User deleted.</h3>" : "<h3>User not found.</h3>");
      out.println("<a href='menu.html'>Back to Menu</a>");
    } catch (Exception e) {
      e.printStackTrace(); out.println("<h3>Error occurred.</h3>");
    }
  }
}
