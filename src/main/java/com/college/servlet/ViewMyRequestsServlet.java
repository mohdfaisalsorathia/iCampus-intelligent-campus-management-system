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
 * Servlet implementation class ViewMyRequestsServlet
 */
@WebServlet("/viewMyRequests")
public class ViewMyRequestsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        String email = (String) session.getAttribute("userEmail");

        String sql = """
            SELECT br.request_id,
                   cl.room_number,
                   br.booking_date,
                   br.start_time,
                   br.end_time,
                   br.purpose,
                   br.status
            FROM BookingRequest br
            JOIN Club c ON br.club_id = c.club_id
            JOIN Classroom cl ON br.classroom_id = cl.classroom_id
            WHERE c.admin_email = ?
            ORDER BY br.booking_date DESC
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            request.setAttribute("myRequests", rs);
            request.getRequestDispatcher("viewMyRequests.jsp")
                   .forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}