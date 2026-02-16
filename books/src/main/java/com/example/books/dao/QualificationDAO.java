package com.example.studentgroups.dao;

import com.example.studentgroups.model.Qualification;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class QualificationDAO {

    public List<Qualification> getAll() {
        List<Qualification> list = new ArrayList<>();
        String sql = "SELECT * FROM qualification";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Qualification q = new Qualification();
                q.setId(rs.getInt("id"));
                q.setNameQualification(rs.getString("namequalification"));
                list.add(q);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
    public void add(Qualification qualification) {
        String sql = "INSERT INTO qualification (namequalification) VALUES (?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, qualification.getNameQualification());
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public void delete(int id) {
        String sql = "DELETE FROM qualification WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public Qualification getById(int id) {
        String sql = "SELECT * FROM qualification WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Qualification q = new Qualification();
                q.setId(rs.getInt("id"));
                q.setNameQualification(rs.getString("namequalification"));
                return q;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void update(Qualification qualification) {
        String sql = "UPDATE qualification SET namequalification = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, qualification.getNameQualification());
            stmt.setInt(2, qualification.getId());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


}
