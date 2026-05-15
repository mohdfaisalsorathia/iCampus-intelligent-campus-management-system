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
 * Servlet to display classrooms booked by the logged-in faculty
 * via the Classroom Finder booking feature.
 */
@WebServlet("/facultyBookings")
public class FacultyBookingsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        String email = (String) session.getAttribute("userEmail");

        String sql = """
            SELECT cb.booking_id,
                   cl.room_number,
                   cb.booking_date,
                   ts.slot_name,
                   cb.purpose
            FROM ClassroomBooking cb
            JOIN Classroom cl ON cb.classroom_id = cl.classroom_id
            JOIN TimeSlot ts ON cb.slot_id = ts.slot_id
            WHERE cb.booked_by_email = ?
            ORDER BY cb.booking_date DESC
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            request.setAttribute("facultyBookings", rs);
            request.getRequestDispatcher("facultyBookings.jsp")
                   .forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
