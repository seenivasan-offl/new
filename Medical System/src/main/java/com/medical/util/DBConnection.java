package com.medical.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {

        Connection con = null;

        try {

            Class.forName("oracle.jdbc.driver.OracleDriver");

            con = DriverManager.getConnection(
                "jdbc:oracle:thin:@10.54.6.8:7867:IOBDB",
                "isl",
                "isl"
            );

            System.out.println("Oracle Connected");

        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }
}