package com.college.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.college.util.DBConnection;

/**
 * Servlet implementation class EditAttendanceServlet
 */
@WebServlet("/editAttendance")
public class EditAttendanceServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        int courseId = Integer.parseInt(request.getParameter("c_id"));

        String sql = """
            SELECT DISTINCT attendance_date, lecture_no
            FROM Attendance
            WHERE c_id = ?
            ORDER BY attendance_date DESC, lecture_no DESC
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, courseId);
            ResultSet rs = ps.executeQuery();

            request.setAttribute("lectureList", rs);
            request.setAttribute("courseId", courseId);

            request.getRequestDispatcher("editAttendanceSessions.jsp")
                   .forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}