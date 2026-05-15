package com.college.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.college.model.Student;
import com.college.util.DBConnection;

public class StudentDAO {

    // Add Student: Insert into Users FIRST (because Student.email has FK to Users.email), then Student
    public boolean addStudent(Student student) {

        String userSql = "INSERT INTO Users (email, password, role) VALUES (?, ?, ?)";
        String studentSql = "INSERT INTO Student (name, email, dept_id, division_id) VALUES (?, ?, ?, ?)";

        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            // Step 1: Insert into Users table FIRST (FK parent)
            PreparedStatement ps1 = conn.prepareStatement(userSql);
            ps1.setString(1, student.getEmail());
            ps1.setString(2, student.getEmail()); // password = email
            ps1.setString(3, "STUDENT");
            ps1.executeUpdate();

            // Step 2: Insert into Student table (FK child - references Users.email)
            PreparedStatement ps2 = conn.prepareStatement(studentSql);
            ps2.setString(1, student.getName());
            ps2.setString(2, student.getEmail());
            ps2.setInt(3, student.getDeptId());
            ps2.setInt(4, student.getDivisionId());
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

    // Fetch All Students
    public List<Student> getAllStudents() {

        List<Student> list = new ArrayList<>();

        String sql = """
            SELECT s.s_id, s.name, s.email,
                   d.dept_name,
                   dv.division_name
            FROM Student s
            JOIN Department d ON s.dept_id = d.dept_id
            JOIN Division dv ON s.division_id = dv.division_id
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Student s = new Student();
                s.setSId(rs.getInt("s_id"));
                s.setName(rs.getString("name"));
                s.setEmail(rs.getString("email"));

                s.setDeptName(rs.getString("dept_name"));
                s.setDivisionName(rs.getString("division_name"));

                list.add(s);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Delete Student: Delete from Users table (ON DELETE CASCADE will auto-delete Student, Enrolls, Attendance)
    public boolean deleteStudent(int id) {

        String getEmailSql = "SELECT email FROM Student WHERE s_id=?";
        String deleteUserSql = "DELETE FROM Users WHERE email=?";

        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            // Step 1: Get email before deleting
            PreparedStatement ps1 = conn.prepareStatement(getEmailSql);
            ps1.setInt(1, id);
            ResultSet rs = ps1.executeQuery();

            String email = null;
            if (rs.next()) {
                email = rs.getString("email");
            }

            if (email == null) {
                conn.rollback();
                return false;
            }

            // Step 2: Delete from Users - ON DELETE CASCADE will auto-delete:
            //   Users -> Student (fk_student_user ON DELETE CASCADE)
            //   Student -> Enrolls (enrolls_ibfk_1 ON DELETE CASCADE)
            //   Enrolls -> Attendance (attendance_ibfk_1 ON DELETE CASCADE)
            PreparedStatement ps2 = conn.prepareStatement(deleteUserSql);
            ps2.setString(1, email);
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
}
