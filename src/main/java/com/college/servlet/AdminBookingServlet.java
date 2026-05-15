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
 * Servlet implementation class AdminBookingServlet
 */
@WebServlet("/manageBookings")
public class AdminBookingServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String sql = """
            SELECT br.request_id,
                   c.club_name,
                   cl.room_number,
                   br.booking_date,
                   br.start_time,
                   br.end_time,
                   br.status
            FROM BookingRequest br
            JOIN Club c ON br.club_id = c.club_id
            JOIN Classroom cl ON br.classroom_id = cl.classroom_id
            ORDER BY br.booking_date DESC
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            request.setAttribute("bookingList", rs);
            request.getRequestDispatcher("manageBookings.jsp")
                   .forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}