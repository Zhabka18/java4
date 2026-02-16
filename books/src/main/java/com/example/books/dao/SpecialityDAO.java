package com.example.studentgroups.dao;

import com.example.studentgroups.model.Speciality;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SpecialityDAO {

    public List<Speciality> getAll() {
        List<Speciality> list = new ArrayList<>();
        String sql = "SELECT * FROM speciality";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Speciality s = new Speciality();
                s.setId(rs.getInt("id"));
                s.setNameSpeciality(rs.getString("namespeciality"));
                s.setProfile(rs.getString("profile"));
                list.add(s);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
    public void add(Speciality speciality) {
        String sql = "INSERT INTO speciality (namespeciality, profile) VALUES (?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, speciality.getNameSpeciality());
            stmt.setString(2, speciality.getProfile());
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM speciality WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public Speciality getById(int id) {
        String sql = "SELECT * FROM speciality WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Speciality s = new Speciality();
                s.setId(rs.getInt("id"));
                s.setNameSpeciality(rs.getString("namespeciality"));
                s.setProfile(rs.getString("profile"));
                return s;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    public void update(Speciality speciality) {
        String sql = "UPDATE speciality SET namespeciality = ?, profile = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, speciality.getNameSpeciality());
            stmt.setString(2, speciality.getProfile());
            stmt.setInt(3, speciality.getId());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
