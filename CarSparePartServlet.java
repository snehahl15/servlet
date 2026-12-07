
package com.xworkz.race.servlet;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/carsparepart", loadOnStartup = 1)
public class CarSparePartServlet extends GenericServlet {

    public CarSparePartServlet() {
        System.out.println("CarSparePartServlet started");
    }

    @Override
    public void service(ServletRequest servletRequest,
                        ServletResponse servletResponse)
            throws ServletException, IOException {

        System.out.println("service method");

        String partName = servletRequest.getParameter("partName");
        System.out.println("partName:" + partName);

        String brand = servletRequest.getParameter("brand");
        System.out.println("brand:" + brand);

        String carModel = servletRequest.getParameter("carModel");
        System.out.println("carModel:" + carModel);

        String partNumber = servletRequest.getParameter("partNumber");
        System.out.println("partNumber:" + partNumber);

        String price = servletRequest.getParameter("price");
        System.out.println("price:" + price);

        String quantity = servletRequest.getParameter("quantity");
        System.out.println("quantity:" + quantity);

        String sellerName = servletRequest.getParameter("sellerName");
        System.out.println("sellerName:" + sellerName);

        String material = servletRequest.getParameter("material");
        System.out.println("material:" + material);

        String warranty = servletRequest.getParameter("warranty");
        System.out.println("warranty:" + warranty);

        String availability = servletRequest.getParameter("availability");
        System.out.println("availability:" + availability);

        HttpServletRequest servlet =
                (HttpServletRequest) servletRequest;

        String contentType = servlet.getHeader("Content-Type");
        System.out.println("Content-Type:" + contentType);

        String accept = servlet.getHeader("Accept");
        System.out.println("Accept:" + accept);

        PrintWriter writer = servletResponse.getWriter();

        writer.println("Welcome to Car Spare Part Store");
        writer.println("Car spare part data processed successfully");
    }
}
