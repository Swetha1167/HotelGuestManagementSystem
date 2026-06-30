package com.hotel.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {

	private static final String URL = "jdbc:oracle:thin:@//172.16.100.12:1521/orcl";
	private static final String USERNAME = "P717824256";
	private static final String PASSWORD = "P717824256";

    public static Connection getDBConnection() {

        Connection con = null;

        try {

            Class.forName("oracle.jdbc.driver.OracleDriver");

            con = DriverManager.getConnection(URL, USERNAME, PASSWORD);

            con.setAutoCommit(false);

        } catch (Exception e) {

            System.out.println("Database Connection Failed");
            e.printStackTrace();
        }

        return con;
    }
}