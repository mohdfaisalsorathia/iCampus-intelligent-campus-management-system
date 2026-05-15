package com.college.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.college.util.DBConnection;

/**
 * Servlet implementation class FacultyAssignedCoursesServlet
 */
@WebServlet("/facultyCourses")
public class FacultyCoursesServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        String email = (String) session.getAttribute("userEmail");

        String sql = """
            SELECT t.c_id, c.name AS course_name,
                   t.division_id, d.division_name
            FROM Faculty f
            JOIN Teaches t ON f.f_id = t.f_id
            JOIN Course c ON c.c_id = t.c_id
            JOIN Division d ON d.division_id = t.division_id
            WHERE f.email = ?
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            request.setAttribute("assignedCourses", rs);
            request.getRequestDispatcher("facultyCourses.jsp")
                   .forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}