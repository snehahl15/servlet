
package com.xworkz.race.servlet;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/factory", loadOnStartup = 1)
public class FactoryServlet extends GenericServlet {

    public FactoryServlet() {
        System.out.println("FactoryServlet started");
    }

    @Override
    public void service(ServletRequest servletRequest,
                        ServletResponse servletResponse)
            throws ServletException, IOException {

        System.out.println("service method");

        String factoryName = servletRequest.getParameter("factoryName");
        System.out.println("factoryName:" + factoryName);

        String location = servletRequest.getParameter("location");
        System.out.println("location:" + location);

        String product = servletRequest.getParameter("product");
        System.out.println("product:" + product);

        String manager = servletRequest.getParameter("manager");
        System.out.println("manager:" + manager);

        String workers = servletRequest.getParameter("workers");
        System.out.println("workers:" + workers);

        String production = servletRequest.getParameter("production");
        System.out.println("production:" + production);

        String shift = servletRequest.getParameter("shift");
        System.out.println("shift:" + shift);

        String machineType = servletRequest.getParameter("machineType");
        System.out.println("machineType:" + machineType);

        String contact = servletRequest.getParameter("contact");
        System.out.println("contact:" + contact);

        String status = servletRequest.getParameter("status");
        System.out.println("status:" + status);

        HttpServletRequest servlet =
                (HttpServletRequest) servletRequest;

        String contentType = servlet.getHeader("Content-Type");
        System.out.println("Content-Type:" + contentType);

        String accept = servlet.getHeader("Accept");
        System.out.println("Accept:" + accept);

        PrintWriter writer = servletResponse.getWriter();

        writer.println("Welcome to Factory");
        writer.println("Factory data processed successfully");
    }
}
