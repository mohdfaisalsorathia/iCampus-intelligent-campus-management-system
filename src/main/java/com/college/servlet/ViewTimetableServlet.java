package com.college.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.*;
import java.util.*;

import com.college.util.DBConnection;

@WebServlet("/viewTimetable")
public class ViewTimetableServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String classroomId = request.getParameter("classroomId");

        try (Connection conn = DBConnection.getConnection()) {

            /* ---------- Load Classrooms ---------- */

            List<Map<String, Object>> classrooms = new ArrayList<>();

            Statement st = conn.createStatement();
            ResultSet rsRooms = st.executeQuery(
                    "SELECT classroom_id, room_number FROM Classroom");

            while (rsRooms.next()) {

                Map<String, Object> room = new HashMap<>();
                room.put("classroom_id", rsRooms.getInt("classroom_id"));
                room.put("room_number", rsRooms.getString("room_number"));

                classrooms.add(room);
            }

            request.setAttribute("classrooms", classrooms);


            /* ---------- Load Timetable (if classroom selected) ---------- */

            if (classroomId != null && !classroomId.isEmpty()) {

                String sql = """
                        SELECT t.day_of_week,
                               t.slot_id,
                               c.name AS course_name
                        FROM Timetable t
                        JOIN Course c ON c.c_id = t.course_id
                        WHERE t.classroom_id = ?
                        """;

                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setInt(1, Integer.parseInt(classroomId));

                ResultSet rs = ps.executeQuery();

                Map<String, String> table = new HashMap<>();

                while (rs.next()) {

                    String key =
                            rs.getString("day_of_week") + "_" +
                            rs.getInt("slot_id");

                    String value = rs.getString("course_name");

                    table.put(key, value);
                }

                request.setAttribute("table", table);
                request.setAttribute("selectedClassroom", classroomId);
            }

            request.getRequestDispatcher("timetable.jsp")
                    .forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}