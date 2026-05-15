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

import com.college.util.DBConnection;

/**
 * Servlet implementation class BookClassroomServlet
 */
@WebServlet("/bookClassroom")
public class BookClassroomServlet extends HttpServlet {

 protected void doGet(HttpServletRequest request,
                      HttpServletResponse response)
        throws ServletException, IOException {

  int roomId = Integer.parseInt(request.getParameter("roomId"));
  String date = request.getParameter("date");
  int slotId = Integer.parseInt(request.getParameter("slotId"));

  HttpSession session = request.getSession();
  String email = (String) session.getAttribute("userEmail");

  String sql = """
   INSERT INTO ClassroomBooking
   (classroom_id, booking_date, slot_id, booked_by_email, purpose)
   VALUES (?, ?, ?, ?, 'Finder Booking')
  """;

  try(Connection conn = DBConnection.getConnection();
      PreparedStatement ps = conn.prepareStatement(sql)){

   ps.setInt(1, roomId);
   ps.setDate(2, java.sql.Date.valueOf(date));
   ps.setInt(3, slotId);
   ps.setString(4, email);

   int rows = ps.executeUpdate();
   System.out.println("Booking inserted: " + rows);

  }catch(Exception e){
   e.printStackTrace();
  }

  response.sendRedirect("classroomFinder");
 }
}