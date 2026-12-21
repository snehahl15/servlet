
package com.xworkz.bruh.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/travelBooking")
public class TravelBookingServlet extends GenericServlet {

    @Override
    public void service(ServletRequest request, ServletResponse response)
            throws ServletException, IOException {

        String travelerName = request.getParameter("travelerName");
        String email = request.getParameter("email");
        String mobile = request.getParameter("mobile");
        String alternateMobile = request.getParameter("alternateMobile");
        String dateOfBirth = request.getParameter("dateOfBirth");
        String gender = request.getParameter("gender");
        String departureCity = request.getParameter("departureCity");
        String destinationCity = request.getParameter("destinationCity");
        String travelDate = request.getParameter("travelDate");
        String returnDate = request.getParameter("returnDate");
        String travelMode = request.getParameter("travelMode");
        String numberOfTravelers = request.getParameter("numberOfTravelers");
        String classType = request.getParameter("classType");
        String accommodationRequired = request.getParameter("accommodationRequired");
        String specialRequirements = request.getParameter("specialRequirements");
        String comments = request.getParameter("comments");

        System.out.println("----- Travel Booking Details -----");
        System.out.println("Traveler Name: " + travelerName);
        System.out.println("Email: " + email);
        System.out.println("Mobile: " + mobile);
        System.out.println("Alternate Mobile: " + alternateMobile);
        System.out.println("Date of Birth: " + dateOfBirth);
        System.out.println("Gender: " + gender);
        System.out.println("Departure City: " + departureCity);
        System.out.println("Destination City: " + destinationCity);
        System.out.println("Travel Date: " + travelDate);
        System.out.println("Return Date: " + returnDate);
        System.out.println("Travel Mode: " + travelMode);
        System.out.println("Number of Travelers: " + numberOfTravelers);
        System.out.println("Class Type: " + classType);
        System.out.println("Accommodation Required: " + accommodationRequired);
        System.out.println("Special Requirements: " + specialRequirements);
        System.out.println("Comments: " + comments);

        response.setContentType("text/html");

        PrintWriter writer = response.getWriter();

        writer.println("<html><body>");
        writer.println("<h2>Travel Booking Request Submitted Successfully!</h2>");
        writer.println("</body></html>");
    }
}
