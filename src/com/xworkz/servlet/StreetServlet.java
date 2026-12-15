package com.xworkz.servlet;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/street", loadOnStartup = 1)
public class StreetServlet extends GenericServlet {

    public StreetServlet() {
        System.out.println("Created Street Servlet");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse)
            throws ServletException, IOException {

        String streetName = servletRequest.getParameter("streetName");
        String city = servletRequest.getParameter("city");
        Integer pinCode = Integer.valueOf(servletRequest.getParameter("pinCode"));
        Double length = Double.valueOf(servletRequest.getParameter("length"));
        Boolean isOneWay = Boolean.valueOf(servletRequest.getParameter("isOneWay"));

        System.out.println("Street Name: " + streetName);
        System.out.println("City: " + city);
        System.out.println("Pin Code: " + pinCode);
        System.out.println("Length: " + length);
        System.out.println("One Way: " + isOneWay);



        servletResponse.getWriter().println("Street Data Processed Successfully");

    }
}