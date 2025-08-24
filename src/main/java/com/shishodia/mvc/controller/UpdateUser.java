package com.shishodia.mvc.controller;

import com.shishodia.mvc.dao.*;
import com.shishodia.mvc.model.User;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/UpdateUser")
public class UpdateUser extends HttpServlet {
  @Override
  protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
    res.setContentType("text/html");
    PrintWriter out = res.getWriter();
    String name = req.getParameter("userName");
    String pass = req.getParameter("userPassword");

    try {
      UserDao dao = new UserDaoImpl();
      User u = new User(); u.setUserName(name); u.setUserPassword(pass);
      int rows = dao.updateUser(u);
      out.println(rows > 0 ? "<h3>Password updated.</h3>" : "<h3>User not found.</h3>");
      out.println("<a href='menu.html'>Back to Menu</a>");
    } catch (Exception e) {
      e.printStackTrace(); out.println("<h3>Error occurred.</h3>");
    }
  }
}
