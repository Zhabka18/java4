package com.example.studentgroups.dao;

import java.sql.Connection;

public class DBTest {
    public static void main(String[] args) {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.println("✅ Успешное подключение к PostgreSQL!");
        } catch (Exception e) {
            System.out.println("❌ Ошибка подключения: " + e.getMessage());
        }
    }
}
