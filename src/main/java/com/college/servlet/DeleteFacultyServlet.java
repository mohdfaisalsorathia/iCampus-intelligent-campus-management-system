package com.college.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;

import com.college.dao.FacultyDAO;

/**
 * Servlet implementation class DeleteFacultyServlet
 */
@WebServlet("/deleteFaculty")
public class DeleteFacultyServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int id = Integer.parseInt(request.getParameter("id"));

            FacultyDAO dao = new FacultyDAO();
            boolean result = dao.deleteFaculty(id);

            if (result) {
                response.sendRedirect("viewFaculty?msg=" + URLEncoder.encode("Faculty deleted successfully!", "UTF-8") + "&msgType=success");
            } else {
                response.sendRedirect("viewFaculty?msg=" + URLEncoder.encode("Error deleting faculty.", "UTF-8") + "&msgType=error");
            }
        } catch (NumberFormatException e) {
            response.sendRedirect("viewFaculty?msg=" + URLEncoder.encode("Invalid faculty ID.", "UTF-8") + "&msgType=error");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("viewFaculty?msg=" + URLEncoder.encode("Unexpected error occurred.", "UTF-8") + "&msgType=error");
        }
    }
}