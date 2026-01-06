package com.example.web;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import java.util.List;
import com.example.model.BeerExpert;


public class BeerSelect extends HttpServlet {

    private BeerExpert beerExpert;

    @Override
    public void init() throws ServletException {
        this.beerExpert = new BeerExpert();
        super.init();
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) 
    throws IOException, ServletException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("Beer Selection Advice<br>");
        String color = request.getParameter("color");
        List<String> result = beerExpert.getBrands(color);
        request.setAttribute("styles", result);
        RequestDispatcher view = request.getRequestDispatcher("result.jsp");
        view.forward(request, response);
    }
}