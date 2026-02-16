package com.example.studentgroups.dao;

import com.example.studentgroups.model.Group;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GroupDAO {

    public List<Group> getAllGroups() {
        List<Group> groups = new ArrayList<>();
        String sql = "SELECT * FROM \"Group\"";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Group group = new Group();
                group.setId(rs.getInt("id"));
                group.setIdSpeciality(rs.getInt("idspeciality"));
                group.setIdQualification(rs.getInt("idqualification"));
                group.setIdFormEducation(rs.getInt("idformeducation"));
                group.setFaculty(rs.getString("faculty"));
                group.setName(rs.getString("name"));
                group.setCourse(rs.getInt("course"));
                group.setCountStudent(rs.getInt("countstudent"));
                group.setCountSubgroup(rs.getInt("countsubgroup"));

                groups.add(group);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        System.out.println("[DB] TOTAL GROUPS FOUND: " + groups.size());
        return groups;
    }

    public void addGroup(Group group) {
        String sql = "INSERT INTO \"Group\" (idspeciality, idqualification, idformeducation, faculty, name, course, countstudent, countsubgroup) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, group.getIdSpeciality());
            pstmt.setInt(2, group.getIdQualification());
            pstmt.setInt(3, group.getIdFormEducation());
            pstmt.setString(4, group.getFaculty());
            pstmt.setString(5, group.getName());
            pstmt.setInt(6, group.getCourse());
            pstmt.setInt(7, group.getCountStudent());
            pstmt.setInt(8, group.getCountSubgroup());

            pstmt.executeUpdate();
            System.out.println("[DB] Group added successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteGroup(int id) {
        String sql = "DELETE FROM \"Group\" WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            System.out.println("[DB] Group deleted successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateGroup(Group group) {
        String sql = "UPDATE \"Group\" SET idspeciality=?, idqualification=?, idformeducation=?, faculty=?, name=?, course=?, countstudent=?, countsubgroup=? WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, group.getIdSpeciality());
            pstmt.setInt(2, group.getIdQualification());
            pstmt.setInt(3, group.getIdFormEducation());
            pstmt.setString(4, group.getFaculty());
            pstmt.setString(5, group.getName());
            pstmt.setInt(6, group.getCourse());
            pstmt.setInt(7, group.getCountStudent());
            pstmt.setInt(8, group.getCountSubgroup());
            pstmt.setInt(9, group.getId());

            pstmt.executeUpdate();
            System.out.println("[DB] Group updated successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Group getGroupById(int id) {
        Group group = null;
        String sql = "SELECT * FROM \"Group\" WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                group = new Group();
                group.setId(rs.getInt("id"));
                group.setIdSpeciality(rs.getInt("idspeciality"));
                group.setIdQualification(rs.getInt("idqualification"));
                group.setIdFormEducation(rs.getInt("idformeducation"));
                group.setFaculty(rs.getString("faculty"));
                group.setName(rs.getString("name"));
                group.setCourse(rs.getInt("course"));
                group.setCountStudent(rs.getInt("countstudent"));
                group.setCountSubgroup(rs.getInt("countsubgroup"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return group;
    }
    public List<Group> searchGroups(String faculty, String name, Integer course) {
        List<Group> result = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT * FROM \"Group\" WHERE 1=1");

        if (faculty != null && !faculty.isEmpty()) {
            sql.append(" AND LOWER(faculty) LIKE LOWER(?)");
        }
        if (name != null && !name.isEmpty()) {
            sql.append(" AND LOWER(name) LIKE LOWER(?)");
        }
        if (course != null) {
            sql.append(" AND course = ?");
        }

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql.toString())) {

            int index = 1;
            if (faculty != null && !faculty.isEmpty()) {
                stmt.setString(index++, "%" + faculty + "%");
            }
            if (name != null && !name.isEmpty()) {
                stmt.setString(index++, "%" + name + "%");
            }
            if (course != null) {
                stmt.setInt(index++, course);
            }

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Group g = new Group();
                g.setId(rs.getInt("id"));
                g.setIdSpeciality(rs.getInt("idspeciality"));
                g.setIdQualification(rs.getInt("idqualification"));
                g.setIdFormEducation(rs.getInt("idformeducation"));
                g.setFaculty(rs.getString("faculty"));
                g.setName(rs.getString("name"));
                g.setCourse(rs.getInt("course"));
                g.setCountStudent(rs.getInt("countstudent"));
                g.setCountSubgroup(rs.getInt("countsubgroup"));
                result.add(g);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return result;
    }

}
