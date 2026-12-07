
package com.xworkz.race.servlet;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/museum", loadOnStartup = 1)
public class MuseumServlet extends GenericServlet {

    public MuseumServlet() {
        System.out.println("MuseumServlet started");
    }

    @Override
    public void service(ServletRequest servletRequest,
                        ServletResponse servletResponse)
            throws ServletException, IOException {

        System.out.println("service method");

        String museumName = servletRequest.getParameter("museumName");
        System.out.println("museumName:" + museumName);

        String location = servletRequest.getParameter("location");
        System.out.println("location:" + location);

        String category = servletRequest.getParameter("category");
        System.out.println("category:" + category);

        String openingTime = servletRequest.getParameter("openingTime");
        System.out.println("openingTime:" + openingTime);

        String closingTime = servletRequest.getParameter("closingTime");
        System.out.println("closingTime:" + closingTime);

        String ticketPrice = servletRequest.getParameter("ticketPrice");
        System.out.println("ticketPrice:" + ticketPrice);

        String guideName = servletRequest.getParameter("guideName");
        System.out.println("guideName:" + guideName);

        String visitorCount = servletRequest.getParameter("visitorCount");
        System.out.println("visitorCount:" + visitorCount);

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

        writer.println("Welcome to Museum");
        writer.println("Museum data processed successfully");
    }
}
