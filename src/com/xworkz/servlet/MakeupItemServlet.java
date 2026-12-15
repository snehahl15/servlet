package com.xworkz.servlet;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/makeup", loadOnStartup = 1)
public class MakeupItemServlet extends GenericServlet {

    public MakeupItemServlet() {
        System.out.println("Created Makeup Item Servlet");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse)
            throws ServletException, IOException {


        String itemName = servletRequest.getParameter("itemName");
        String brand = servletRequest.getParameter("brand");
        String category = servletRequest.getParameter("category");
        String shade = servletRequest.getParameter("shade");
        String skinType = servletRequest.getParameter("skinType");
        String finish = servletRequest.getParameter("finish");
        String fragrance = servletRequest.getParameter("fragrance");
        String ingredients = servletRequest.getParameter("ingredients");
        String country = servletRequest.getParameter("country");
        String manufacturer = servletRequest.getParameter("manufacturer");

        Integer quantity = Integer.valueOf(servletRequest.getParameter("quantity"));
        Double price = Double.valueOf(servletRequest.getParameter("price"));
        Double weight = Double.valueOf(servletRequest.getParameter("weight"));
        Integer shelfLife = Integer.valueOf(servletRequest.getParameter("shelfLife"));
        Boolean waterProof = Boolean.valueOf(servletRequest.getParameter("waterProof"));



        System.out.println("Item Name: " + itemName);
        System.out.println("Brand: " + brand);
        System.out.println("Category: " + category);
        System.out.println("Shade: " + shade);
        System.out.println("Skin Type: " + skinType);
        System.out.println("Finish: " + finish);
        System.out.println("Fragrance: " + fragrance);
        System.out.println("Ingredients: " + ingredients);
        System.out.println("Country: " + country);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Quantity: " + quantity);
        System.out.println("Price: " + price);
        System.out.println("Weight: " + weight);
        System.out.println("Shelf Life: " + shelfLife);
        System.out.println("Waterproof: " + waterProof);


        servletResponse.getWriter().println("Makeup Item Data Processed Successfully");

    }
}