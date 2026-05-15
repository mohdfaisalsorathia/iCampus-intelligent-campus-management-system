package com.college.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;

import com.college.util.DBConnection;

/**
 * Servlet implementation class ClassroomFinderPageServlet
 */
@WebServlet("/classroomFinder")
public class ClassroomFinderPageServlet extends HttpServlet {

 protected void doGet(HttpServletRequest request,
                      HttpServletResponse response)
        throws ServletException, IOException {

  try(Connection conn = DBConnection.getConnection()){

   ResultSet rs = conn.createStatement()
      .executeQuery("SELECT * FROM TimeSlot");

   request.setAttribute("slotList", rs);

   request.getRequestDispatcher("classroomFinder.jsp")
          .forward(request,response);

  }catch(Exception e){
   e.printStackTrace();
  }
 }
}