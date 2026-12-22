
package com.xworkz.bruh.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;

@WebServlet("/hotelBooking")
@MultipartConfig
public class HotelBookingServlet extends GenericServlet {

    @Override
    public void service(ServletRequest request, ServletResponse response)
            throws ServletException, IOException {

        String guestName = request.getParameter("guestName");
        String email = request.getParameter("email");
        String mobile = request.getParameter("mobile");
        String alternateMobile = request.getParameter("alternateMobile");
        String checkInDate = request.getParameter("checkInDate");
        String checkOutDate = request.getParameter("checkOutDate");
        String numberOfGuests = request.getParameter("numberOfGuests");
        String numberOfRooms = request.getParameter("numberOfRooms");
        String roomType = request.getParameter("roomType");
        String hotelName = request.getParameter("hotelName");
        String city = request.getParameter("city");
        String address = request.getParameter("address");
        String paymentMethod = request.getParameter("paymentMethod");
        String specialRequirements = request.getParameter("specialRequirements");
        String identityProof = request.getParameter("identityProof");
        String comments = request.getParameter("comments");

        System.out.println("Guest Name: " + guestName);
        System.out.println("Email: " + email);
        System.out.println("Mobile: " + mobile);
        System.out.println("Alternate Mobile: " + alternateMobile);
        System.out.println("Check-in Date: " + checkInDate);
        System.out.println("Check-out Date: " + checkOutDate);
        System.out.println("Number of Guests: " + numberOfGuests);
        System.out.println("Number of Rooms: " + numberOfRooms);
        System.out.println("Room Type: " + roomType);
        System.out.println("Hotel Name: " + hotelName);
        System.out.println("City: " + city);
        System.out.println("Address: " + address);
        System.out.println("Payment Method: " + paymentMethod);
        System.out.println("Special Requirements: " + specialRequirements);
        System.out.println("Identity Proof: " + identityProof);
        System.out.println("Comments: " + comments);

        response.setContentType("text/html");

        PrintWriter writer = response.getWriter();
        writer.println("<html><body>");
        writer.println("<h2>Hotel Booking Submitted Successfully!</h2>");
        writer.println("</body></html>");
    }
}
