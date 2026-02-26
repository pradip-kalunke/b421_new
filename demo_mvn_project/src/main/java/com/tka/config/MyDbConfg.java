package com.tka.config;

import java.sql.Connection;
import java.sql.DriverManager;

public class MyDbConfg {

	public static Connection getMyDbConnection() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			String url = "jdbc:mysql://localhost:3306/studSys?createDatabaseIfNotExist=true";
			String mysqlId="root";
			String pass="root";
			Connection con = DriverManager.getConnection(url, mysqlId, pass);
			return con;
		}catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

}
