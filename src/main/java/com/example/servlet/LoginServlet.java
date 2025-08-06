package com.example.servlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet{

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            String action = req.getParameter("action");
            System.out.println("action :" + action );
            if ("login".equals(action)) {
                String username = req.getParameter("username");
                String password = req.getParameter("password");
                System.out.println("action, username, password: " + action + ", " + username + ", " + password);
                if ("rohit@gmail.com".equals(username) && "rohit@123".equals(password)) {
                    System.out.println("Login successfull!");
                    HttpSession session = req.getSession();
                    session.setAttribute("username", username );
                    resp.sendRedirect(req.getContextPath() + "/management");
                }
                else {
                    System.out.println("Login failed!");
                    HttpSession session = req.getSession();
                    session.setAttribute("username", null );
                }
            }
        }catch(Exception e){
            throw new ServletException("Error");
        }
    }

}
