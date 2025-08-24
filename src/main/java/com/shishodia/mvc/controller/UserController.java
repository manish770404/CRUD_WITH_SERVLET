package com.shishodia.mvc.controller;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import javax.servlet.ServletContext;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.shishodia.mvc.dao.UserDao;
import com.shishodia.mvc.dao.UserDaoImpl;
import com.shishodia.mvc.model.User;

@WebServlet("/UserController") // Mapping
public class UserController extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        String userName = req.getParameter("userName");
        String userPassword = req.getParameter("userPassword");

        User	 user = new User();
        user.setUserName(userName);
        user.setUserPassword(userPassword);

        try {
            UserDao userDao = new UserDaoImpl();
            boolean response = userDao.validate(user);

            if (response) {
                ServletContext sc = getServletContext();
                sc.setAttribute("uname", userName);
                res.sendRedirect("WelcomeView");
            } else {
                res.sendRedirect("ErrorView");
            }

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            res.sendRedirect("ErrorView");
        }
    }
}
