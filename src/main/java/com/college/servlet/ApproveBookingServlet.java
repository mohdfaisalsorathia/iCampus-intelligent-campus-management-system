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
 * Servlet implementation class ApproveBookingServlet
 */
@WebServlet("/approveBooking")
public class ApproveBookingServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        int requestId = Integer.parseInt(request.getParameter("id"));

        String getRequestSql = """
            SELECT classroom_id, booking_date, start_time, end_time
            FROM BookingRequest
            WHERE request_id = ?
        """;

        String conflictSql = """
            SELECT *
            FROM BookingRequest
            WHERE classroom_id = ?
            AND booking_date = ?
            AND status = 'APPROVED'
            AND (
                (start_time < ? AND end_time > ?)
                OR
                (start_time < ? AND end_time > ?)
                OR
                (? <= start_time AND ? >= end_time)
            )
        """;

        String approveSql = """
            UPDATE BookingRequest
            SET status = 'APPROVED'
            WHERE request_id = ?
        """;

        try (Connection conn = DBConnection.getConnection()) {

            PreparedStatement ps1 = conn.prepareStatement(getRequestSql);
            ps1.setInt(1, requestId);
            ResultSet rs = ps1.executeQuery();

            int classroomId = 0;
            java.sql.Date date = null;
            java.sql.Time start = null;
            java.sql.Time end = null;

            if (rs.next()) {
                classroomId = rs.getInt("classroom_id");
                date = rs.getDate("booking_date");
                start = rs.getTime("start_time");
                end = rs.getTime("end_time");
            }

            PreparedStatement ps2 = conn.prepareStatement(conflictSql);
            ps2.setInt(1, classroomId);
            ps2.setDate(2, date);
            ps2.setTime(3, end);
            ps2.setTime(4, start);
            ps2.setTime(5, end);
            ps2.setTime(6, start);
            ps2.setTime(7, start);
            ps2.setTime(8, end);

            ResultSet conflictRs = ps2.executeQuery();

            if (conflictRs.next()) {
                response.getWriter().println("Conflict detected! Cannot approve.");
                return;
            }

            PreparedStatement ps3 = conn.prepareStatement(approveSql);
            ps3.setInt(1, requestId);
            ps3.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        response.sendRedirect("manageBookings");
    }
}