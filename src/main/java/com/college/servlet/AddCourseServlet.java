package com.college.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.college.dao.CourseDAO;
import com.college.model.Course;

@WebServlet("/addCourse")
public class AddCourseServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        int deptId = Integer.parseInt(request.getParameter("deptId"));

        Course course = new Course(name, deptId);

        CourseDAO dao = new CourseDAO();
        dao.addCourse(course);

        response.sendRedirect("viewCourses");
    }
}