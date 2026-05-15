package com.college.servlet;

import java.io.IOException;
import java.util.List;

import com.college.dao.StudentDAO;
import com.college.model.Student;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/viewStudents")
public class ViewStudentsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        StudentDAO dao = new StudentDAO();
        List<Student> students = dao.getAllStudents();

        request.setAttribute("studentList", students);

        // Pass through msg and msgType query params for toast messages
        String msg = request.getParameter("msg");
        String msgType = request.getParameter("msgType");
        if (msg != null) {
            request.setAttribute("msg", msg);
            request.setAttribute("msgType", msgType);
        }

        RequestDispatcher rd = request.getRequestDispatcher("viewStudents.jsp");
        rd.forward(request, response);
    }
}