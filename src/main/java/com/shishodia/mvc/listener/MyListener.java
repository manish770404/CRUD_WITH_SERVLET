package com.shishodia.mvc.listener;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

@WebListener
public class MyListener implements ServletContextListener {
	 
	
	public void contextInitialized(ServletContextEvent e) {
		System.out.println("Load data.....");
	}
	
	
	public void contextDestroyed(ServletContextEvent e) {
		
		System.out.println("Unload data.....");
	}
	
	

}
										