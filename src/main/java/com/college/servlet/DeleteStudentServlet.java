package com.college.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;

import com.college.dao.StudentDAO;

/**
 * Servlet implementation class DeleteStudentServlet
 */
@WebServlet("/deleteStudent")
public class DeleteStudentServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int id = Integer.parseInt(request.getParameter("id"));

            StudentDAO dao = new StudentDAO();
            boolean result = dao.deleteStudent(id);

            if (result) {
                response.sendRedirect("viewStudents?msg=" + URLEncoder.encode("Student deleted successfully!", "UTF-8") + "&msgType=success");
            } else {
                response.sendRedirect("viewStudents?msg=" + URLEncoder.encode("Error deleting student.", "UTF-8") + "&msgType=error");
            }
        } catch (NumberFormatException e) {
            response.sendRedirect("viewStudents?msg=" + URLEncoder.encode("Invalid student ID.", "UTF-8") + "&msgType=error");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("viewStudents?msg=" + URLEncoder.encode("Unexpected error occurred.", "UTF-8") + "&msgType=error");
        }
    }
}