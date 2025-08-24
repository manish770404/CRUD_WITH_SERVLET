package com.shishodia.mvc.dao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MyConnection {
    private static Connection connection;
    
    public static Connection getConnection() throws SQLException, ClassNotFoundException {
    	String driverName="com.mysql.cj.jdbc.Driver";
		String url="jdbc:mysql://localhost:3306/arun";
		String uname="root";
		String upass="Akansha@12345";
    	if(connection==null) {
    		 Class.forName(driverName);
        	 connection=DriverManager.getConnection(url,uname,upass);	
    	}
    	return connection;
    }
}
