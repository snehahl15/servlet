package com.xworkz.servlet;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/hotel", loadOnStartup = 1)
public class HotelServlet extends GenericServlet {

    public HotelServlet() {
        System.out.println("Created Hotel Servlet");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse)
            throws ServletException, IOException {

        String hotelName = servletRequest.getParameter("hotelName");
        String location = servletRequest.getParameter("location");
        String city = servletRequest.getParameter("city");
        String state = servletRequest.getParameter("state");
        String country = servletRequest.getParameter("country");
        String hotelType = servletRequest.getParameter("hotelType");
        String ownerName = servletRequest.getParameter("ownerName");
        String email = servletRequest.getParameter("email");
        String phoneNumber = servletRequest.getParameter("phoneNumber");
        String address = servletRequest.getParameter("address");
        String wifi = servletRequest.getParameter("wifi");
        String parking = servletRequest.getParameter("parking");
        String swimmingPool = servletRequest.getParameter("swimmingPool");
        String restaurant = servletRequest.getParameter("restaurant");
        String checkInTime = servletRequest.getParameter("checkInTime");

        Integer hotelId = Integer.valueOf(servletRequest.getParameter("hotelId"));
        Integer totalRooms = Integer.valueOf(servletRequest.getParameter("totalRooms"));
        Integer availableRooms = Integer.valueOf(servletRequest.getParameter("availableRooms"));
        Integer starRating = Integer.valueOf(servletRequest.getParameter("starRating"));
        Integer floors = Integer.valueOf(servletRequest.getParameter("floors"));

        Double roomPrice = Double.valueOf(servletRequest.getParameter("roomPrice"));
        Double hotelRating = Double.valueOf(servletRequest.getParameter("hotelRating"));

        Boolean isAC = Boolean.valueOf(servletRequest.getParameter("isAC"));
        Boolean isPetFriendly = Boolean.valueOf(servletRequest.getParameter("isPetFriendly"));
        Boolean isAvailable = Boolean.valueOf(servletRequest.getParameter("isAvailable"));

        System.out.println("Hotel Name: " + hotelName);
        System.out.println("Location: " + location);
        System.out.println("City: " + city);
        System.out.println("State: " + state);
        System.out.println("Country: " + country);
        System.out.println("Hotel Type: " + hotelType);
        System.out.println("Owner Name: " + ownerName);
        System.out.println("Email: " + email);
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("Address: " + address);
        System.out.println("WiFi: " + wifi);
        System.out.println("Parking: " + parking);
        System.out.println("Swimming Pool: " + swimmingPool);
        System.out.println("Restaurant: " + restaurant);
        System.out.println("Check In Time: " + checkInTime);
        System.out.println("Hotel ID: " + hotelId);
        System.out.println("Total Rooms: " + totalRooms);
        System.out.println("Available Rooms: " + availableRooms);
        System.out.println("Star Rating: " + starRating);
        System.out.println("Floors: " + floors);
        System.out.println("Room Price: " + roomPrice);
        System.out.println("Hotel Rating: " + hotelRating);
        System.out.println("AC: " + isAC);
        System.out.println("Pet Friendly: " + isPetFriendly);
        System.out.println("Available: " + isAvailable);

        servletResponse.getWriter().println("Hotel Data Processed Successfully");

    }
}