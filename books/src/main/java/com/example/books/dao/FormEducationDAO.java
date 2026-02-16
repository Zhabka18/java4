package com.example.studentgroups.dao;

import com.example.studentgroups.model.FormEducation;
import java.sql.*;
import java.util.*;

public class FormEducationDAO {

    public List<FormEducation> getAll() {
        List<FormEducation> list = new ArrayList<>();
        String sql = "SELECT * FROM FormEducation";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                FormEducation form = new FormEducation();
                form.setId(rs.getInt("id"));
                form.setNameForm(rs.getString("nameForm"));
                list.add(form);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public void add(FormEducation form) {
        String sql = "INSERT INTO FormEducation (nameForm) VALUES (?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, form.getNameForm());
            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM FormEducation WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public FormEducation getById(int id) {
        String sql = "SELECT * FROM FormEducation WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                FormEducation form = new FormEducation();
                form.setId(rs.getInt("id"));
                form.setNameForm(rs.getString("nameForm"));
                return form;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public void update(FormEducation form) {
        String sql = "UPDATE FormEducation SET nameForm = ? WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, form.getNameForm());
            pstmt.setInt(2, form.getId());
            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
