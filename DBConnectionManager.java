package com.management;

import java.io.*;
import java.sql.*;
import java.util.*;

public class DBConnectionManager {
	
	private static Connection con=null;
	private static Properties props=new Properties();
	
	public static Connection getConnection()
	{
		try 
		{
			FileInputStream fis=null;
			fis=new FileInputStream("database.properties");
			props.load(fis);
			
			String driver=props.getProperty("DB_DRIVER_CLASS");
			String url=props.getProperty("DB_URL");
			String username=props.getProperty("DB_USERNAME");
			String password=props.getProperty("DB_PASSWORD");
			
			Class.forName(driver);
			con = DriverManager.getConnection(url,username,password);
			//System.out.println("Database connected successfully");
		}
		catch(Exception e) 
		{
			e.printStackTrace();
		}
		return con;
	}

}


