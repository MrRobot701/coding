package com.example;

import jakarta.servlet.*;

public class MyServletContextListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent event) {
        ServletContext context = event.getServletContext();
        String dogBreed = context.getInitParameter("breed");
        Dog dog = new Dog(dogBreed);
        context.setAttribute("dog", dog);
    }

    @Override
    public void contextDestroyed(ServletContextEvent event) {
        
    }
}