package com.college.servlet;

import java.io.IOException;
import java.net.URLEncoder;

import com.college.dao.StudentDAO;
import com.college.model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/addStudent")
public class AddStudentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            String name = request.getParameter("name");
            String email = request.getParameter("email");
            int deptId = Integer.parseInt(request.getParameter("deptId"));
            int divisionId = Integer.parseInt(request.getParameter("divisionId"));

            Student student = new Student(name, email, deptId, divisionId);

            StudentDAO dao = new StudentDAO();
            boolean result = dao.addStudent(student);

            if (result) {
                response.sendRedirect("viewStudents?msg=" + URLEncoder.encode("Student added successfully!", "UTF-8") + "&msgType=success");
            } else {
                response.sendRedirect("addStudent.jsp?msg=" + URLEncoder.encode("Error adding student. Email may already exist.", "UTF-8") + "&msgType=error");
            }
        } catch (NumberFormatException e) {
            response.sendRedirect("addStudent.jsp?msg=" + URLEncoder.encode("Invalid department or division selection.", "UTF-8") + "&msgType=error");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("addStudent.jsp?msg=" + URLEncoder.encode("Unexpected error occurred.", "UTF-8") + "&msgType=error");
        }
    }
}