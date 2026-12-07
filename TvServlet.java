
package com.xworkz.race.servlet;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/tv", loadOnStartup = 1)
public class TvServlet extends GenericServlet {

    public TvServlet() {
        System.out.println("TvServlet started");
    }

    @Override
    public void service(ServletRequest servletRequest,
                        ServletResponse servletResponse)
            throws ServletException, IOException {

        System.out.println("service method");

        String brand = servletRequest.getParameter("brand");
        System.out.println("brand:" + brand);

        String model = servletRequest.getParameter("model");
        System.out.println("model:" + model);

        String size = servletRequest.getParameter("size");
        System.out.println("size:" + size);

        String type = servletRequest.getParameter("type");
        System.out.println("type:" + type);

        String resolution = servletRequest.getParameter("resolution");
        System.out.println("resolution:" + resolution);

        String price = servletRequest.getParameter("price");
        System.out.println("price:" + price);

        String color = servletRequest.getParameter("color");
        System.out.println("color:" + color);

        String warranty = servletRequest.getParameter("warranty");
        System.out.println("warranty:" + warranty);

        String seller = servletRequest.getParameter("seller");
        System.out.println("seller:" + seller);

        String paymentMode = servletRequest.getParameter("paymentMode");
        System.out.println("paymentMode:" + paymentMode);

        HttpServletRequest servlet =
                (HttpServletRequest) servletRequest;

        String contentType = servlet.getHeader("Content-Type");
        System.out.println("Content-Type:" + contentType);

        String accept = servlet.getHeader("Accept");
        System.out.println("Accept:" + accept);

        PrintWriter writer = servletResponse.getWriter();

        writer.println("Welcome to TV Store");
        writer.println("TV data processed successfully");
    }
}
