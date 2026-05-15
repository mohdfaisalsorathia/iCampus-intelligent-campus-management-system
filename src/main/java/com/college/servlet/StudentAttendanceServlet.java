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
 * Servlet implementation class StudentAttendanceServlet
 */
@WebServlet("/viewAttendance")
public class StudentAttendanceServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        String email = (String) session.getAttribute("userEmail");

        String sql = """
            SELECT 
                c.name AS course_name,
                COUNT(a.lecture_no) AS total_lectures,
                SUM(CASE WHEN a.status = 'Present' THEN 1 ELSE 0 END) AS present_count,
                ROUND(
                    (SUM(CASE WHEN a.status = 'Present' THEN 1 ELSE 0 END) 
                    / COUNT(a.lecture_no)) * 100, 2
                ) AS percentage
            FROM Attendance a
            JOIN Course c ON a.c_id = c.c_id
            JOIN Student s ON a.s_id = s.s_id
            WHERE s.email = ?
            GROUP BY c.c_id
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            request.setAttribute("attendanceData", rs);
            request.getRequestDispatcher("viewAttendance.jsp")
                   .forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}