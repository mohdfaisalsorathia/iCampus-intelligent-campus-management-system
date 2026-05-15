package com.college.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import com.college.util.DBConnection;

/**
 * Servlet implementation class UpdateAttendanceServlet
 */
@WebServlet("/updateAttendance")
public class UpdateAttendanceServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        int courseId = Integer.parseInt(request.getParameter("courseId"));
        String date = request.getParameter("date");
        int lectureNo = Integer.parseInt(request.getParameter("lectureNo"));

        String[] studentIds = request.getParameterValues("studentId");

        String sql = """
            UPDATE Attendance
            SET status = ?
            WHERE s_id = ?
            AND c_id = ?
            AND attendance_date = ?
            AND lecture_no = ?
        """;

        try (Connection conn = DBConnection.getConnection()) {

            PreparedStatement ps = conn.prepareStatement(sql);

            for (String sid : studentIds) {

                int studentId = Integer.parseInt(sid);
                String status = request.getParameter("status_" + sid);

                ps.setString(1, status);
                ps.setInt(2, studentId);
                ps.setInt(3, courseId);
                ps.setDate(4, java.sql.Date.valueOf(date));
                ps.setInt(5, lectureNo);

                ps.addBatch();
            }

            ps.executeBatch();

        } catch (Exception e) {
            e.printStackTrace();
        }

        response.sendRedirect("facultyCourses");
    }
}