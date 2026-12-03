
package com.xworkz.race.servlet;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/paint", loadOnStartup = 1)
public class PaintServlet extends GenericServlet {

    public PaintServlet() {
        System.out.println("PaintServlet started");
    }

    @Override
    public void service(ServletRequest servletRequest,
                        ServletResponse servletResponse)
            throws ServletException, IOException {

        System.out.println("service method");

        String brand = servletRequest.getParameter("brand");
        System.out.println("brand:" + brand);

        String color = servletRequest.getParameter("color");
        System.out.println("color:" + color);

        String paintType = servletRequest.getParameter("paintType");
        System.out.println("paintType:" + paintType);

        String quantity = servletRequest.getParameter("quantity");
        System.out.println("quantity:" + quantity);

        String price = servletRequest.getParameter("price");
        System.out.println("price:" + price);

        String finish = servletRequest.getParameter("finish");
        System.out.println("finish:" + finish);

        String usage = servletRequest.getParameter("usage");
        System.out.println("usage:" + usage);

        String dealerName = servletRequest.getParameter("dealerName");
        System.out.println("dealerName:" + dealerName);

        String manufactureDate = servletRequest.getParameter("manufactureDate");
        System.out.println("manufactureDate:" + manufactureDate);

        String warranty = servletRequest.getParameter("warranty");
        System.out.println("warranty:" + warranty);

        HttpServletRequest servlet =
                (HttpServletRequest) servletRequest;

        String contentType = servlet.getHeader("Content-Type");
        System.out.println("Content-Type:" + contentType);

        String accept = servlet.getHeader("Accept");
        System.out.println("Accept:" + accept);

        PrintWriter writer = servletResponse.getWriter();

        writer.println("Welcome to Paint Store");
        writer.println("Paint data processed successfully");
    }
}
