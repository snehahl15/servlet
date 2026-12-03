
package com.xworkz.race.servlet;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/land", loadOnStartup = 1)
public class LandServlet extends GenericServlet {

    public LandServlet() {
        System.out.println("LandServlet started");
    }

    @Override
    public void service(ServletRequest servletRequest,
                        ServletResponse servletResponse)
            throws ServletException, IOException {

        System.out.println("service method");

        String ownerName = servletRequest.getParameter("ownerName");
        System.out.println("ownerName:" + ownerName);

        String location = servletRequest.getParameter("location");
        System.out.println("location:" + location);

        String landType = servletRequest.getParameter("landType");
        System.out.println("landType:" + landType);

        String area = servletRequest.getParameter("area");
        System.out.println("area:" + area);

        String price = servletRequest.getParameter("price");
        System.out.println("price:" + price);

        String surveyNumber = servletRequest.getParameter("surveyNumber");
        System.out.println("surveyNumber:" + surveyNumber);

        String soilType = servletRequest.getParameter("soilType");
        System.out.println("soilType:" + soilType);

        String waterSource = servletRequest.getParameter("waterSource");
        System.out.println("waterSource:" + waterSource);

        String registration = servletRequest.getParameter("registration");
        System.out.println("registration:" + registration);

        String status = servletRequest.getParameter("status");
        System.out.println("status:" + status);

        HttpServletRequest servlet =
                (HttpServletRequest) servletRequest;

        String contentType = servlet.getHeader("Content-Type");
        System.out.println("Content-Type:" + contentType);

        String accept = servlet.getHeader("Accept");
        System.out.println("Accept:" + accept);

        PrintWriter writer = servletResponse.getWriter();

        writer.println("Welcome to Land Registration");
        writer.println("Land data processed successfully");
    }
}
