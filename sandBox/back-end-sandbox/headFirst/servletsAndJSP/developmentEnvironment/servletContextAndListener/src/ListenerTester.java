package com.example;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

public class ListenerTester extends HttpServlet {

    @Override
    public void doGet(HttpServletRequest request, 
    HttpServletResponse response) throws IOException, ServletException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("test context attributes set by listener <br>");
        out.println("<br>");
        Dog dog = (Dog) getServletContext().getAttribute("dog");
        out.println("Dog\'s breed is: " + dog.getBreed());

        if (request.isUserInRole("Loh")) {
            out.println("And time is " + new Date());
        }
    }
}