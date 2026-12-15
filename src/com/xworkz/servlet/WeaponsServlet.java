package com.xworkz.servlet;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/weapons", loadOnStartup = 1)
public class WeaponsServlet extends GenericServlet {

    public WeaponsServlet() {
        System.out.println("Created Weapons Servlet");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse)
            throws ServletException, IOException {

        String weaponName = servletRequest.getParameter("weaponName");
        String category = servletRequest.getParameter("category");
        String manufacturer = servletRequest.getParameter("manufacturer");
        String country = servletRequest.getParameter("country");
        String material = servletRequest.getParameter("material");
        String purpose = servletRequest.getParameter("purpose");

        Integer weaponId = Integer.valueOf(servletRequest.getParameter("weaponId"));
        Integer weight = Integer.valueOf(servletRequest.getParameter("weight"));

        Double price = Double.valueOf(servletRequest.getParameter("price"));

        Boolean isLicensed = Boolean.valueOf(servletRequest.getParameter("isLicensed"));

        System.out.println("Weapon Name: " + weaponName);
        System.out.println("Category: " + category);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Country: " + country);
        System.out.println("Material: " + material);
        System.out.println("Purpose: " + purpose);
        System.out.println("Weapon ID: " + weaponId);
        System.out.println("Weight: " + weight);
        System.out.println("Price: " + price);
        System.out.println("Licensed: " + isLicensed);



        servletResponse.getWriter().println("Weapons Data Processed Successfully");


    }
}