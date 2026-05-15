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
 * Servlet implementation class AssignCourseServlet
 */
@WebServlet("/assignCourse")
public class  AssignCourseServlet extends HttpServlet {

    // Show assignment form
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        try (Connection conn = DBConnection.getConnection()) {

            ResultSet facultyList = conn.createStatement()
                .executeQuery("SELECT f_id, name FROM Faculty");

            ResultSet courseList = conn.createStatement()
                .executeQuery("SELECT c_id, name FROM Course");

            ResultSet divisionList = conn.createStatement()
                .executeQuery("SELECT division_id, division_name FROM Division");

            request.setAttribute("facultyList", facultyList);
            request.setAttribute("courseList", courseList);
            request.setAttribute("divisionList", divisionList);

            request.getRequestDispatcher("assignCourse.jsp")
                   .forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Handle assignment
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        int facultyId = Integer.parseInt(request.getParameter("facultyId"));
        int courseId = Integer.parseInt(request.getParameter("courseId"));
        int divisionId = Integer.parseInt(request.getParameter("divisionId"));

        String sql = "INSERT INTO Teaches (f_id, c_id, division_id) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, facultyId);
            ps.setInt(2, courseId);
            ps.setInt(3, divisionId);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        response.sendRedirect("adminDashboard.jsp");
    }
}