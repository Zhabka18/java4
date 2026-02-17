package com.example.books.dao;

import com.example.books.model.Book;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {

    public List<Book> getAllBooks() {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT * FROM \"book\"";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Book book = new Book();
                book.setId(rs.getInt("id"));
                book.setAuthorId(rs.getInt("idauthor"));
                book.setPublishId(rs.getInt("idpublish"));
                book.setTitle(rs.getString("title"));
                book.setCode(rs.getString("code"));
                book.setYearPublish(rs.getInt("yearpublish"));
                book.setCountPage(rs.getInt("countpage"));
                book.setPrice(rs.getDouble("price"));
                book.setHardcover(rs.getBoolean("hardcover"));
                book.setAbstract_(rs.getString("abstract"));
                book.setStatus(rs.getString("status"));

                books.add(book);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        System.out.println("[DB] TOTAL BOOKS FOUND: " + books.size());
        return books;
    }

    public void addBook(Book book) {
        String sql = "INSERT INTO \"Book\" (idauthor, idpublish, title, code, yearpublish, countpage, price, hardcover, abstract, status) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, book.getAuthorId());
            pstmt.setInt(2, book.getPublishId());
            pstmt.setString(3, book.getTitle());
            pstmt.setString(4, book.getCode());
            pstmt.setInt(5, book.getYearPublish());
            pstmt.setInt(6, book.getCountPage());
            pstmt.setDouble(7, book.getPrice());
            pstmt.setBoolean(8, book.isHardcover());
            pstmt.setString(9, book.getAbstract_());
            pstmt.setString(10, book.getStatus());

            pstmt.executeUpdate();
            System.out.println("[DB] Book added successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteBook(int id) {
        String sql = "DELETE FROM \"Book\" WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            System.out.println("[DB] Book deleted successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateBook(Book book) {
        String sql = "UPDATE \"Book\" SET idauthor=?, idpublish=?, title=?, code=?, yearpublish=?, countpage=?, price=?, hardcover=?, abstract=?, status=? WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, book.getAuthorId());
            pstmt.setInt(2, book.getPublishId());
            pstmt.setString(3, book.getTitle());
            pstmt.setString(4, book.getCode());
            pstmt.setInt(5, book.getYearPublish());
            pstmt.setInt(6, book.getCountPage());
            pstmt.setDouble(7, book.getPrice());
            pstmt.setBoolean(8, book.isHardcover());
            pstmt.setString(9, book.getAbstract_());
            pstmt.setString(10, book.getStatus());
            pstmt.setInt(11, book.getId());

            pstmt.executeUpdate();
            System.out.println("[DB] Book updated successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Book getBookById(int id) {
        Book book = null;
        String sql = "SELECT * FROM \"Book\" WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                book = new Book();
                book.setId(rs.getInt("id"));
                book.setAuthorId(rs.getInt("idauthor"));
                book.setPublishId(rs.getInt("idpublish"));
                book.setTitle(rs.getString("title"));
                book.setCode(rs.getString("code"));
                book.setYearPublish(rs.getInt("yearpublish"));
                book.setCountPage(rs.getInt("countpage"));
                book.setPrice(rs.getDouble("price"));
                book.setHardcover(rs.getBoolean("hardcover"));
                book.setAbstract_(rs.getString("abstract"));
                book.setStatus(rs.getString("status"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return book;
    }

    public List<Book> searchBooks(String title, String code, Integer yearpublish, String status) {
        List<Book> result = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT * FROM \"Book\" WHERE 1=1");

        if (title != null && !title.isEmpty()) {
            sql.append(" AND LOWER(title) LIKE LOWER(?)");
        }
        if (code != null && !code.isEmpty()) {
            sql.append(" AND LOWER(code) LIKE LOWER(?)");
        }
        if (yearpublish != null) {
            sql.append(" AND yearpublish = ?");
        }
        if (status != null && !status.isEmpty()) {
            sql.append(" AND LOWER(status) LIKE LOWER(?)");
        }

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql.toString())) {

            int index = 1;
            if (title != null && !title.isEmpty()) {
                stmt.setString(index++, "%" + title + "%");
            }
            if (code != null && !code.isEmpty()) {
                stmt.setString(index++, "%" + code + "%");
            }
            if (yearpublish != null) {
                stmt.setInt(index++, yearpublish);
            }
            if (status != null && !status.isEmpty()) {
                stmt.setString(index++, "%" + status + "%");
            }

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Book b = new Book();
                b.setId(rs.getInt("id"));
                b.setAuthorId(rs.getInt("idauthor"));
                b.setPublishId(rs.getInt("idpublish"));
                b.setTitle(rs.getString("title"));
                b.setCode(rs.getString("code"));
                b.setYearPublish(rs.getInt("yearpublish"));
                b.setCountPage(rs.getInt("countpage"));
                b.setPrice(rs.getDouble("price"));
                b.setHardcover(rs.getBoolean("hardcover"));
                b.setAbstract_(rs.getString("abstract"));
                b.setStatus(rs.getString("status"));
                result.add(b);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return result;
    }

}