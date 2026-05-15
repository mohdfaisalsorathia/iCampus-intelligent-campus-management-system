package com.college.dao;

import java.sql.*;
import java.util.*;
import com.college.model.Faculty;
import com.college.util.DBConnection;

public class FacultyDAO {

    // Add Faculty: Insert into Users FIRST (because Faculty.email has FK to Users.email), then Faculty
    public boolean addFaculty(Faculty faculty) {

        String userSql = "INSERT INTO Users (email, password, role) VALUES (?, ?, ?)";
        String facultySql = "INSERT INTO Faculty (name, email, dept_id) VALUES (?, ?, ?)";

        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            // Step 1: Insert into Users table FIRST (FK parent)
            PreparedStatement ps1 = conn.prepareStatement(userSql);
            ps1.setString(1, faculty.getEmail());
            ps1.setString(2, faculty.getEmail()); // password = email
            ps1.setString(3, "FACULTY");
            ps1.executeUpdate();

            // Step 2: Insert into Faculty table (FK child - references Users.email)
            PreparedStatement ps2 = conn.prepareStatement(facultySql);
            ps2.setString(1, faculty.getName());
            ps2.setString(2, faculty.getEmail());
            ps2.setInt(3, faculty.getDeptId());
            ps2.executeUpdate();

            conn.commit();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            if (conn != null) {
                try { conn.rollback(); } catch (SQLException se) { se.printStackTrace(); }
            }
            return false;
        } finally {
            if (conn != null) {
                try { conn.close(); } catch (SQLException se) { se.printStackTrace(); }
            }
        }
    }

    // View Faculty
    public List<Faculty> getAllFaculty() {

        List<Faculty> list = new ArrayList<>();

        String sql = """
            SELECT f.f_id, f.name, f.email, d.dept_name
            FROM Faculty f
            JOIN Department d ON f.dept_id = d.dept_id
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Faculty f = new Faculty();
                f.setFId(rs.getInt("f_id"));
                f.setName(rs.getString("name"));
                f.setEmail(rs.getString("email"));
                f.setDeptName(rs.getString("dept_name"));

                list.add(f);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Delete Faculty: Try Users delete (cascade), fallback to direct Faculty delete for old rows
    public boolean deleteFaculty(int id) {

        String getEmailSql = "SELECT email FROM Faculty WHERE f_id=?";
        String deleteUserSql = "DELETE FROM Users WHERE email=?";
        String deleteFacultySql = "DELETE FROM Faculty WHERE f_id=?";

        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            // Step 1: Get the email before deleting
            PreparedStatement ps1 = conn.prepareStatement(getEmailSql);
            ps1.setInt(1, id);
            ResultSet rs = ps1.executeQuery();

            String email = null;
            if (rs.next()) {
                email = rs.getString("email");
            }

            // Step 2: Try delete from Users (cascade auto-deletes Faculty + Teaches)
            int usersDeleted = 0;
            if (email != null) {
                PreparedStatement ps2 = conn.prepareStatement(deleteUserSql);
                ps2.setString(1, email);
                usersDeleted = ps2.executeUpdate();
            }

            // Step 3: If no Users row existed (old data), delete Faculty directly
            //   Teaches has ON DELETE CASCADE from Faculty, so it auto-cleans
            if (usersDeleted == 0) {
                PreparedStatement ps3 = conn.prepareStatement(deleteFacultySql);
                ps3.setInt(1, id);
                ps3.executeUpdate();
            }

            conn.commit();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            if (conn != null) {
                try { conn.rollback(); } catch (SQLException se) { se.printStackTrace(); }
            }
            return false;
        } finally {
            if (conn != null) {
                try { conn.close(); } catch (SQLException se) { se.printStackTrace(); }
            }
        }
    }
}