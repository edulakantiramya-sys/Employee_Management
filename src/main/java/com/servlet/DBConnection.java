package com.servlet;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	private static  Connection connection=null;
public DBConnection()
{
	
}
public static Connection getConnection() throws SQLException, ClassNotFoundException
{
	Class.forName("com.mysql.cj.jdbc.Driver");
	if(connection==null)
	{
	 connection=DriverManager.getConnection(constants.URL,constants.USERNAME,constants.PASSWORD);
	}
	return connection;
}
}
