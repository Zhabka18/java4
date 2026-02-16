package com.example.studentgroups.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL = "jdbc:postgresql://localhost:5432/student_groups";
    private static final String USER = "postgres"; // ← замени при необходимости
    private static final String PASSWORD = "fil123"; // ← сюда твой пароль

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
