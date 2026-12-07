package com.xworkz.race.servlet;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/saloon",loadOnStartup = 1)

public class SaloonServlet extends GenericServlet {


    public  SaloonServlet(){
        System.out.println("SaloonServlet started");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("service method");

     String name =  servletRequest.getParameter("name");
        System.out.println("name:"+name);
     String age = servletRequest.getParameter("age");
        System.out.println("age:"+age);
     String gender = servletRequest.getParameter("gender");
        System.out.println("gender:"+gender);
     String service = servletRequest.getParameter("service");
        System.out.println("service:"+service);
     String hairstyle = servletRequest.getParameter("hairstyle");
        System.out.println("hairstyle:"+hairstyle);
     String phone = servletRequest.getParameter("phone");
        System.out.println("phone:"+phone);
     String price = servletRequest.getParameter("price");
        System.out.println("price:"+price);
     String staffName = servletRequest.getParameter("staffName");
        System.out.println("staffName:"+staffName);
     String appointmentTime = servletRequest.getParameter("appointmentTime");
        System.out.println("appointmentTime:"+appointmentTime);
     String paymentMode  = servletRequest.getParameter("paymentMode");
        System.out.println("paymentMode:"+paymentMode);


        HttpServletRequest servlet =(HttpServletRequest) servletRequest;
        String contentType = servlet.getHeader("content-Type");
        System.out.println("content-Type:"+contentType);

        String accept = servlet.getHeader("accept");
        System.out.println("accept:"+accept);





        PrintWriter writer = servletResponse.getWriter();

        writer.println("Welcome to Saloon");
        writer.println("Saloon Appointment data processed  successfully");
    }
}
