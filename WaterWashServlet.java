
package com.xworkz.race.servlet;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/waterwash", loadOnStartup = 1)
public class WaterWashServlet extends GenericServlet {

    public WaterWashServlet() {
        System.out.println("WaterWashServlet started");
    }

    @Override
    public void service(ServletRequest servletRequest,
                        ServletResponse servletResponse)
            throws ServletException, IOException {

        System.out.println("service method");

        String customerName = servletRequest.getParameter("customerName");
        System.out.println("customerName:" + customerName);

        String vehicleType = servletRequest.getParameter("vehicleType");
        System.out.println("vehicleType:" + vehicleType);

        String vehicleNumber = servletRequest.getParameter("vehicleNumber");
        System.out.println("vehicleNumber:" + vehicleNumber);

        String washType = servletRequest.getParameter("washType");
        System.out.println("washType:" + washType);

        String price = servletRequest.getParameter("price");
        System.out.println("price:" + price);

        String staffName = servletRequest.getParameter("staffName");
        System.out.println("staffName:" + staffName);

        String appointmentDate = servletRequest.getParameter("appointmentDate");
        System.out.println("appointmentDate:" + appointmentDate);

        String appointmentTime = servletRequest.getParameter("appointmentTime");
        System.out.println("appointmentTime:" + appointmentTime);

        String paymentMode = servletRequest.getParameter("paymentMode");
        System.out.println("paymentMode:" + paymentMode);

        String status = servletRequest.getParameter("status");
        System.out.println("status:" + status);

        HttpServletRequest servlet =
                (HttpServletRequest) servletRequest;

        String contentType = servlet.getHeader("Content-Type");
        System.out.println("Content-Type:" + contentType);

        String accept = servlet.getHeader("Accept");
        System.out.println("Accept:" + accept);

        PrintWriter writer = servletResponse.getWriter();

        writer.println("Welcome to Water Wash Center");
        writer.println("Water wash data processed successfully");
    }
}
