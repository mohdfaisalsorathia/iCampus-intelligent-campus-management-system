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
 * Servlet implementation class ViewEnrolledCoursesServlet
 */
@WebServlet("/viewEnrolledCourses")
public class ViewEnrolledCoursesServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        String email = (String) session.getAttribute("userEmail");

        String sql = """
            SELECT c.name AS course_name,
                   d.division_name,
                   f.name AS faculty_name
            FROM Enrolls e
            JOIN Student s ON e.s_id = s.s_id
            JOIN Course c ON e.c_id = c.c_id
            JOIN Division d ON e.division_id = d.division_id
            LEFT JOIN Teaches t ON t.c_id = e.c_id AND t.division_id = e.division_id
            LEFT JOIN Faculty f ON f.f_id = t.f_id
            WHERE s.email = ?
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            request.setAttribute("enrolledCourses", rs);
            request.getRequestDispatcher("viewEnrolledCourses.jsp")
                   .forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}