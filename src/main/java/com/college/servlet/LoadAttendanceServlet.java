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
 * Servlet implementation class LoadAttendanceServlet
 */
@WebServlet("/loadAttendance")
public class LoadAttendanceServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        int courseId = Integer.parseInt(request.getParameter("c_id"));
        String date = request.getParameter("date");
        int lectureNo = Integer.parseInt(request.getParameter("lectureNo"));

        String sql = """
            SELECT s.s_id, s.name, a.status
            FROM Attendance a
            JOIN Student s ON s.s_id = a.s_id
            WHERE a.c_id = ?
            AND a.attendance_date = ?
            AND a.lecture_no = ?
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, courseId);
            ps.setDate(2, java.sql.Date.valueOf(date));
            ps.setInt(3, lectureNo);

            ResultSet rs = ps.executeQuery();

            request.setAttribute("attendanceList", rs);
            request.setAttribute("courseId", courseId);
            request.setAttribute("date", date);
            request.setAttribute("lectureNo", lectureNo);

            request.getRequestDispatcher("editAttendance.jsp")
                   .forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}