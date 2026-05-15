package com.college.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLIntegrityConstraintViolationException;

import com.college.util.DBConnection;

/**
 * Servlet implementation class SubmitAttendanceServlet
 */
@WebServlet("/submitAttendance")
public class SubmitAttendanceServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        int courseId = Integer.parseInt(request.getParameter("courseId"));
        String attendanceDate = request.getParameter("attendanceDate");
        int lectureNo = Integer.parseInt(request.getParameter("lectureNo"));

        String[] studentIds = request.getParameterValues("studentId");

        String sql = """
            INSERT INTO Attendance 
            (s_id, c_id, attendance_date, lecture_no, status)
            VALUES (?, ?, ?, ?, ?)
        """;

        try (Connection conn = DBConnection.getConnection()) {

            conn.setAutoCommit(false);

            PreparedStatement ps = conn.prepareStatement(sql);

            for (String sid : studentIds) {

                int studentId = Integer.parseInt(sid);
                String status = request.getParameter("status_" + sid);

                ps.setInt(1, studentId);
                ps.setInt(2, courseId);
                ps.setDate(3, java.sql.Date.valueOf(attendanceDate));
                ps.setInt(4, lectureNo);
                ps.setString(5, status);

                ps.addBatch();
            }

            ps.executeBatch();
            conn.commit();

        } catch (SQLIntegrityConstraintViolationException e) {
            response.getWriter().println("Attendance already marked for this lecture.");
            return;
        } catch (Exception e) {
            e.printStackTrace();
        }

        response.sendRedirect("facultyCourses");
    }
}