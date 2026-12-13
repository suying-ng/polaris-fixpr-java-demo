package com.example.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class App {
    // CASE 3: Hardcoded secret -> Flagged in SAST, silently skipped for Fix PR
    private static final String DB_PASSWORD = "SuperSecretPassword123!";

    // CASE 4: SQL Injection -> Eligible CWE for SAST Fix PR (when AI Analysis is enabled)
    public ResultSet getUserById(String userId) throws Exception {
        Connection conn = DriverManager.getConnection("jdbc:h2:mem:test", "sa", DB_PASSWORD);
        Statement stmt = conn.createStatement();
        String query = "SELECT * FROM users WHERE id = '" + userId + "'";
        return stmt.executeQuery(query);
    }
}
