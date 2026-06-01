package com.day6assessment.utils;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {

    private static final String URL =
            "jdbc:postgresql://localhost:5432/bugtracker";

    private static final String USER = "postgres";
    private static final String PASSWORD = "root@123";

    public static Connection getConnection() throws Exception {

        return DriverManager.getConnection(
                URL,
                USER,
                PASSWORD
        );
    }
}