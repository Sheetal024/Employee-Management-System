package com.mypackage;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
public class db {
    static Connection  conn = null;
    private static final String url = "jdbc:mysql://localhost:3306/testdb";
    private static final String user = "root";
    private static final String password = "Avsssnih#321"; 
    public static Connection connect() {
        try {
        return DriverManager.getConnection(url, user, password);
    
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
        
    }
}

  