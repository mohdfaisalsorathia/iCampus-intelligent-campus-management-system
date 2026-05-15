package com.college.dao;

import java.sql.*;
import java.util.*;

import com.college.model.Course;
import com.college.util.DBConnection;

public class CourseDAO {

    // Add Course
    public boolean addCourse(Course course) {

        String sql = "INSERT INTO Course (name, dept_id) VALUES (?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, course.getName());
            ps.setInt(2, course.getDeptId());

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Get All Courses (with department name)
    public List<Course> getAllCourses() {

        List<Course> list = new ArrayList<>();

        String sql = """
            SELECT c.c_id, c.name, d.dept_name
            FROM Course c
            JOIN Department d ON c.dept_id = d.dept_id
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Course c = new Course();
                c.setCId(rs.getInt("c_id"));
                c.setName(rs.getString("name"));
                c.setDeptName(rs.getString("dept_name"));

                list.add(c);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Delete Course
    public boolean deleteCourse(int id) {

        String sql = "DELETE FROM Course WHERE c_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}