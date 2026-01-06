package com.example;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import java.util.Date;

public class MyServlet extends HttpServlet {

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        PrintWriter out = response.getWriter();
        Date today = new Date();
        String html = "<html><head></head><body><h1 align=\"center\">My Chapter 1 Servlet</h1><br>" +
                       today + "</body></html>";
        out.println(html);
    }
}