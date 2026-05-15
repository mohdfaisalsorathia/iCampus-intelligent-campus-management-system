package com.college.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;

import com.college.dao.FacultyDAO;
import com.college.model.Faculty;

/**
 * Servlet implementation class AddFacultyServlet
 */
@WebServlet("/addFaculty")
public class AddFacultyServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        try {
            String name = request.getParameter("name");
            String email = request.getParameter("email");
            int deptId = Integer.parseInt(request.getParameter("deptId"));

            Faculty faculty = new Faculty(name, email, deptId);

            FacultyDAO dao = new FacultyDAO();
            boolean result = dao.addFaculty(faculty);

            if (result) {
                response.sendRedirect("viewFaculty?msg=" + URLEncoder.encode("Faculty added successfully!", "UTF-8") + "&msgType=success");
            } else {
                response.sendRedirect("addFaculty.jsp?msg=" + URLEncoder.encode("Error adding faculty. Email may already exist.", "UTF-8") + "&msgType=error");
            }
        } catch (NumberFormatException e) {
            response.sendRedirect("addFaculty.jsp?msg=" + URLEncoder.encode("Invalid department selection.", "UTF-8") + "&msgType=error");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("addFaculty.jsp?msg=" + URLEncoder.encode("Unexpected error occurred.", "UTF-8") + "&msgType=error");
        }
    }
}