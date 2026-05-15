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
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.college.util.DBConnection;

/**
 * Servlet implementation class FindClassroomServlet
 */
@WebServlet("/findClassroom")
public class FindClassroomServlet extends HttpServlet {

 protected void doPost(HttpServletRequest request,
                       HttpServletResponse response)
        throws ServletException, IOException {

  String date = request.getParameter("date");
  int slotId = Integer.parseInt(request.getParameter("slotId"));

  LocalDate localDate = LocalDate.parse(date);
  DayOfWeek day = localDate.getDayOfWeek();

  String dayOfWeek = day.toString().substring(0, 3);

  String sql = """
   SELECT classroom_id, room_number
   FROM Classroom
   WHERE classroom_id NOT IN (

     SELECT classroom_id
     FROM Timetable
     WHERE day_of_week = ?
     AND slot_id = ?

     UNION

     SELECT classroom_id
     FROM ClassroomBooking
     WHERE booking_date = ?
     AND slot_id = ?
   )
  """;

  try(Connection conn = DBConnection.getConnection();
      PreparedStatement ps = conn.prepareStatement(sql)){

   ps.setString(1, dayOfWeek);
   ps.setInt(2, slotId);
   ps.setDate(3, java.sql.Date.valueOf(date));
   ps.setInt(4, slotId);

   List<Map<String,Object>> rooms = new ArrayList<>();

   ResultSet rs = ps.executeQuery();

   while(rs.next()){
       Map<String,Object> room = new HashMap<>();
       room.put("classroom_id", rs.getInt("classroom_id"));
       room.put("room_number", rs.getString("room_number"));
       rooms.add(room);
   }

   request.setAttribute("availableRooms", rooms);
   request.setAttribute("date", date);
   request.setAttribute("slotId", slotId);

   request.getRequestDispatcher("availableClassrooms.jsp")
          .forward(request,response);

  }catch(Exception e){
   e.printStackTrace();
  }
 }
}