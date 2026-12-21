
package com.xworkz.bruh.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/shopping")
public class ShoppingServlet extends GenericServlet {

    @Override
    public void service(ServletRequest request, ServletResponse response)
            throws ServletException, IOException {

        String customerName = request.getParameter("customerName");
        String email = request.getParameter("email");
        String mobile = request.getParameter("mobile");
        String dob = request.getParameter("dob");
        String gender = request.getParameter("gender");
        String address = request.getParameter("address");
        String city = request.getParameter("city");
        String state = request.getParameter("state");
        String pincode = request.getParameter("pincode");
        String productName = request.getParameter("productName");
        String category = request.getParameter("category");
        String quantity = request.getParameter("quantity");
        String paymentMethod = request.getParameter("paymentMethod");
        String deliveryDate = request.getParameter("deliveryDate");
        String deliveryInstructions = request.getParameter("deliveryInstructions");
        String comments = request.getParameter("comments");

        System.out.println("Customer Name: " + customerName);
        System.out.println("Email: " + email);
        System.out.println("Mobile: " + mobile);
        System.out.println("Date of Birth: " + dob);
        System.out.println("Gender: " + gender);
        System.out.println("Address: " + address);
        System.out.println("City: " + city);
        System.out.println("State: " + state);
        System.out.println("Pincode: " + pincode);
        System.out.println("Product Name: " + productName);
        System.out.println("Category: " + category);
        System.out.println("Quantity: " + quantity);
        System.out.println("Payment Method: " + paymentMethod);
        System.out.println("Delivery Date: " + deliveryDate);
        System.out.println("Delivery Instructions: " + deliveryInstructions);
        System.out.println("Comments: " + comments);

        response.setContentType("text/html");

        PrintWriter writer = response.getWriter();
        writer.println("<html><body>");
        writer.println("<h2>Shopping Order Submitted Successfully!</h2>");
        writer.println("</body></html>");
    }
}
