package com.college.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

import com.college.dao.CourseDAO;
import com.college.model.Course;

/**
 * Servlet implementation class ViewCoursesServlet
 */
@WebServlet("/viewCourses")
public class ViewCoursesServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        CourseDAO dao = new CourseDAO();
        List<Course> courses = dao.getAllCourses();

        request.setAttribute("courseList", courses);

        RequestDispatcher rd =
            request.getRequestDispatcher("viewCourses.jsp");

        rd.forward(request, response);
    }
}
