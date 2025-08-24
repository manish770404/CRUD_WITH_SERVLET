package com.shishodia.mvc.middleware;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;

@WebFilter("/UserController")
public class MyFilter implements Filter {

	@Override
	public void doFilter(ServletRequest req, ServletResponse res, FilterChain fc)throws IOException, ServletException {
		res.setContentType("text/html");
		PrintWriter out=res.getWriter();
		String userPassword=req.getParameter("userPassword");
		
		if(userPassword.length()<3 ||userPassword.length()>6  ) {
			out.println("<h1>Check your Length </h1>");
			// RequestDispatcher two method include forward,sendRedirect
		}else {
			fc.doFilter(req, res);
			System.out.println("Filter out");
			
		}
		
		
		
	}

	

}
