package com.shishodia.mvc.view;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletContext;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/WelcomeView")
public class WelcomeView extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.setContentType("text/html");  
        PrintWriter out = res.getWriter();
        ServletContext sc = getServletContext();
        String uname = (String) sc.getAttribute("uname");

        out.println("<html>");
        out.println("<head>");
        out.println("<title>Welcome Page</title>");
        out.println("<link rel='stylesheet' type='text/css' href='CSS/welcome.css'>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='welcome-box'>");
        out.println("<h1>Welcome, " + "Manish" + " &#127881;</h1>"); 
        out.println("<br><a href='menu.html'>Go to Menu</a>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }
}
