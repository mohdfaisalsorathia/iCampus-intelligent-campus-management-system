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

@WebServlet("/createBooking")
public class CreateBookingServlet extends HttpServlet {

    // =========================
    // LOAD CLASSROOM DROPDOWN
    // =========================
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        try (Connection conn = DBConnection.getConnection()) {

            ResultSet rs = conn.createStatement()
                .executeQuery("SELECT classroom_id, room_number FROM Classroom");

            request.setAttribute("classrooms", rs);
            request.getRequestDispatcher("createBooking.jsp")
                   .forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // =========================
    // HANDLE BOOKING SUBMISSION
    // =========================
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        String email = (String) session.getAttribute("userEmail");

        int classroomId = Integer.parseInt(request.getParameter("classroomId"));
        String bookingDate = request.getParameter("bookingDate");
        String startTime = request.getParameter("startTime");
        String endTime = request.getParameter("endTime");
        String purpose = request.getParameter("purpose");

        String getClubSql = "SELECT club_id FROM Club WHERE admin_email=?";
        String insertSql = """
            INSERT INTO BookingRequest
            (club_id, classroom_id, booking_date, start_time, end_time, purpose)
            VALUES (?, ?, ?, ?, ?, ?)
        """;

        try (Connection conn = DBConnection.getConnection()) {

            // Get club_id using admin email
            PreparedStatement ps1 = conn.prepareStatement(getClubSql);
            ps1.setString(1, email);
            ResultSet rs = ps1.executeQuery();

            int clubId = 0;
            if (rs.next()) {
                clubId = rs.getInt("club_id");
            } else {
                response.sendRedirect("clubDashboard.jsp?error=NoClubFound");
                return;
            }

            // Insert booking request
            PreparedStatement ps2 = conn.prepareStatement(insertSql);
            ps2.setInt(1, clubId);
            ps2.setInt(2, classroomId);
            ps2.setDate(3, java.sql.Date.valueOf(bookingDate));
            ps2.setTime(4, java.sql.Time.valueOf(startTime + ":00"));
            ps2.setTime(5, java.sql.Time.valueOf(endTime + ":00"));
            ps2.setString(6, purpose);

            ps2.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("clubDashboard.jsp?error=ServerError");
            return;
        }

        response.sendRedirect("clubDashboard.jsp?success=BookingRequested");
    }
}