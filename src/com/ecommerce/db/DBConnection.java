package com.ecommerce.db;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() throws Exception {
        String url = "jdbc:mysql://localhost:3306/ecommerce_db"; // apna DB name
        String user = "root";  // apna MySQL username
        String password = "MYSQL@789"; // apna MySQL password

        return DriverManager.getConnection(url, user, password);
    }
}