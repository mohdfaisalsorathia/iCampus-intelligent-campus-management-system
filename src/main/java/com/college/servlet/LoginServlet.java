package com.college.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.college.dao.LoginDAO;

/**
 * Servlet implementation class LoginServlet
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendRedirect("login.jsp");
    }

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        LoginDAO dao = new LoginDAO();
        String role = dao.validateUser(email, password);

        if (role != null) {

            HttpSession session = request.getSession();
            session.setAttribute("userEmail", email);
            session.setAttribute("userRole", role);

            switch (role) {
                case "ADMIN":
                    response.sendRedirect("adminDashboard.jsp");
                    break;
                case "FACULTY":
                    response.sendRedirect("facultyDashboard.jsp");
                    break;
                case "STUDENT":
                    response.sendRedirect("studentDashboard.jsp");
                    break;
                case "CLUB_ADMIN":
                    response.sendRedirect("clubDashboard.jsp");
                    break;
            }

        } else {
        	response.sendRedirect("login.jsp?error=true");
        }
    }
}