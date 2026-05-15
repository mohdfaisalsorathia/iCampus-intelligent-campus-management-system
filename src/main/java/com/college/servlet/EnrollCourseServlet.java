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
 * Servlet implementation class EnrollCourseServlet
 */
@WebServlet("/enrollCourse")
public class EnrollCourseServlet extends HttpServlet {

    // Show courses
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        String email = (String) session.getAttribute("userEmail");

        String getDeptSql = "SELECT dept_id, s_id FROM Student WHERE email=?";
        String getCoursesSql = "SELECT c_id, name FROM Course WHERE dept_id=?";

        try (Connection conn = DBConnection.getConnection()) {

            // Get student's dept_id
            PreparedStatement ps1 = conn.prepareStatement(getDeptSql);
            ps1.setString(1, email);
            ResultSet rs1 = ps1.executeQuery();

            int deptId = 0;
            int studentId = 0;

            if (rs1.next()) {
                deptId = rs1.getInt("dept_id");
                studentId = rs1.getInt("s_id");
            }

            // Fetch courses of that department
            PreparedStatement ps2 = conn.prepareStatement(getCoursesSql);
            ps2.setInt(1, deptId);
            ResultSet rs2 = ps2.executeQuery();

            request.setAttribute("courseList", rs2);
            request.getRequestDispatcher("enrollCourse.jsp")
                   .forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Handle enrollment
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
throws ServletException, IOException {

HttpSession session = request.getSession();
String email = (String) session.getAttribute("userEmail");

int courseId = Integer.parseInt(request.getParameter("courseId"));

String getStudentSql = "SELECT s_id, division_id FROM Student WHERE email=?";
String checkSql = "SELECT * FROM Enrolls WHERE s_id=? AND c_id=?";
String enrollSql = "INSERT INTO Enrolls (s_id, c_id, division_id) VALUES (?, ?, ?)";

try (Connection conn = DBConnection.getConnection()) {

// Get student details
PreparedStatement ps1 = conn.prepareStatement(getStudentSql);
ps1.setString(1, email);
ResultSet rs1 = ps1.executeQuery();

int studentId = 0;
int divisionId = 0;

if (rs1.next()) {
  studentId = rs1.getInt("s_id");
  divisionId = rs1.getInt("division_id");
}

// 🔎 Check if already enrolled
PreparedStatement psCheck = conn.prepareStatement(checkSql);
psCheck.setInt(1, studentId);
psCheck.setInt(2, courseId);
ResultSet rsCheck = psCheck.executeQuery();

if (rsCheck.next()) {
  // Already enrolled
  request.setAttribute("message", "Already Enrolled in this course!");
  request.getRequestDispatcher("enrollCourse.jsp")
         .forward(request, response);
  return;
}

// ✅ Insert enrollment
PreparedStatement ps2 = conn.prepareStatement(enrollSql);
ps2.setInt(1, studentId);
ps2.setInt(2, courseId);
ps2.setInt(3, divisionId);
ps2.executeUpdate();

request.setAttribute("message", "Enrollment Successful!");
request.getRequestDispatcher("enrollCourse.jsp")
     .forward(request, response);

} catch (Exception e) {
e.printStackTrace();
}
}
}