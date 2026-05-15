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
 * Servlet implementation class MarkAttendanceServlet
 */
@WebServlet("/markAttendance")
public class MarkAttendanceServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        int courseId = Integer.parseInt(request.getParameter("c_id"));
        int divisionId = Integer.parseInt(request.getParameter("division_id"));

        String sql = """
            SELECT s.s_id, s.name
            FROM Enrolls e
            JOIN Student s ON s.s_id = e.s_id
            WHERE e.c_id = ? AND e.division_id = ?
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, courseId);
            ps.setInt(2, divisionId);

            ResultSet rs = ps.executeQuery();

            request.setAttribute("studentList", rs);
            request.setAttribute("courseId", courseId);
            request.setAttribute("divisionId", divisionId);

            request.getRequestDispatcher("markAttendance.jsp")
                   .forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}