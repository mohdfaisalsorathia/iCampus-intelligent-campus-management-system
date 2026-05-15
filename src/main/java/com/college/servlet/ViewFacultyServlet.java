package com.college.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

import com.college.dao.FacultyDAO;
import com.college.model.Faculty;

/**
 * Servlet implementation class ViewFacultyServlet
 */
@WebServlet("/viewFaculty")
public class ViewFacultyServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        FacultyDAO dao = new FacultyDAO();
        List<Faculty> list = dao.getAllFaculty();

        request.setAttribute("facultyList", list);

        // Pass through msg and msgType query params for toast messages
        String msg = request.getParameter("msg");
        String msgType = request.getParameter("msgType");
        if (msg != null) {
            request.setAttribute("msg", msg);
            request.setAttribute("msgType", msgType);
        }

        request.getRequestDispatcher("viewFaculty.jsp")
               .forward(request, response);
    }
}