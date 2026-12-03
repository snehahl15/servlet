
package com.xworkz.race.servlet;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/stadium", loadOnStartup = 1)
public class StadiumServlet extends GenericServlet {

    public StadiumServlet() {
        System.out.println("StadiumServlet started");
    }

    @Override
    public void service(ServletRequest servletRequest,
                        ServletResponse servletResponse)
            throws ServletException, IOException {

        System.out.println("service method");

        String stadiumName = servletRequest.getParameter("stadiumName");
        System.out.println("stadiumName:" + stadiumName);

        String city = servletRequest.getParameter("city");
        System.out.println("city:" + city);

        String sport = servletRequest.getParameter("sport");
        System.out.println("sport:" + sport);

        String capacity = servletRequest.getParameter("capacity");
        System.out.println("capacity:" + capacity);

        String owner = servletRequest.getParameter("owner");
        System.out.println("owner:" + owner);

        String groundType = servletRequest.getParameter("groundType");
        System.out.println("groundType:" + groundType);

        String ticketPrice = servletRequest.getParameter("ticketPrice");
        System.out.println("ticketPrice:" + ticketPrice);

        String eventName = servletRequest.getParameter("eventName");
        System.out.println("eventName:" + eventName);

        String openingTime = servletRequest.getParameter("openingTime");
        System.out.println("openingTime:" + openingTime);

        String status = servletRequest.getParameter("status");
        System.out.println("status:" + status);

        HttpServletRequest servlet =
                (HttpServletRequest) servletRequest;

        String contentType = servlet.getHeader("Content-Type");
        System.out.println("Content-Type:" + contentType);

        String accept = servlet.getHeader("Accept");
        System.out.println("Accept:" + accept);

        PrintWriter writer = servletResponse.getWriter();

        writer.println("Welcome to Stadium");
        writer.println("Stadium data processed successfully");
    }
}
