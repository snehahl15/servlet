package com.xworkz.bruh.servlet;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet("/lifecycle")
public class LifeCycleServlet implements Servlet {

    public LifeCycleServlet() {
        System.out.println("Created Servlet");
    }
/*
    public LifeCycleServlet(String name) {
        System.out.println("Created Servlet: " + name);
    }*/

    @Override
    public void init(ServletConfig servletConfig) throws ServletException {
        System.out.println("Servlet is Initialized");
    }

    @Override
    public ServletConfig getServletConfig() {
        return null;
    }

    @Override
    public void service(ServletRequest servletRequest,
                        ServletResponse servletResponse)
            throws ServletException, IOException {

        System.out.println("Service method called");
    }

    @Override
    public String getServletInfo() {
        return "Servlet Life Cycle Example";
    }

    @Override
    public void destroy() {
        System.out.println("Servlet destroyed");
    }
}