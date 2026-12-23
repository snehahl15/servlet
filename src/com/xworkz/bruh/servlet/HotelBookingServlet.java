
package com.xworkz.bruh.servlet;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.Part;

@WebServlet("/hotelBooking")
@MultipartConfig(
        maxFileSize = 5242880,
        maxRequestSize = 10485760
)
public class HotelBookingServlet extends GenericServlet {

    @Override
    public void service(ServletRequest request, ServletResponse response)
            throws ServletException, IOException {

        // Convert ServletRequest into HttpServletRequest
        HttpServletRequest httpRequest = (HttpServletRequest) request;

        // Receive form data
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

        // Receive uploaded ID proof
        Part filePart = httpRequest.getPart("idProof");

        String fileName = "No file uploaded";
        String filePath = "Not available";

        if (filePart != null && filePart.getSize() > 0) {

            // Local folder path
            String uploadPath = "D:/uploads/hotelBooking";

            // Create folder if it does not exist
            File folder = new File(uploadPath);

            if (!folder.exists()) {
                folder.mkdirs();
            }

            // Get only the file name
            fileName = new File(filePart.getSubmittedFileName()).getName();

            // Save uploaded file
            filePart.write(uploadPath + File.separator + fileName);

            filePath = uploadPath + File.separator + fileName;
        }

        // Print received details in console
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
        System.out.println("Uploaded File Name: " + fileName);
        System.out.println("Saved File Path: " + filePath);

        // Set response content type
        response.setContentType("text/html;charset=UTF-8");

        PrintWriter writer = response.getWriter();

        // Bootstrap response page
        writer.println("<!DOCTYPE html>");
        writer.println("<html>");
        writer.println("<head>");
        writer.println("<title>Hotel Booking Response</title>");
        writer.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");
        writer.println("</head>");

        writer.println("<body class='bg-light'>");
        writer.println("<div class='container mt-5'>");
        writer.println("<div class='card shadow'>");
        writer.println("<div class='card-header bg-success text-white'>");
        writer.println("<h3 class='text-center'>Hotel Booking Submitted Successfully!</h3>");
        writer.println("</div>");

        writer.println("<div class='card-body'>");
        writer.println("<h5 class='text-primary mb-3'>Booking Details</h5>");

        writer.println("<p><b>Guest Name:</b> " + guestName + "</p>");
        writer.println("<p><b>Email:</b> " + email + "</p>");
        writer.println("<p><b>Mobile:</b> " + mobile + "</p>");
        writer.println("<p><b>Alternate Mobile:</b> " + alternateMobile + "</p>");
        writer.println("<p><b>Check-in Date:</b> " + checkInDate + "</p>");
        writer.println("<p><b>Check-out Date:</b> " + checkOutDate + "</p>");
        writer.println("<p><b>Number of Guests:</b> " + numberOfGuests + "</p>");
        writer.println("<p><b>Number of Rooms:</b> " + numberOfRooms + "</p>");
        writer.println("<p><b>Room Type:</b> " + roomType + "</p>");
        writer.println("<p><b>Hotel Name:</b> " + hotelName + "</p>");
        writer.println("<p><b>City:</b> " + city + "</p>");
        writer.println("<p><b>Address:</b> " + address + "</p>");
        writer.println("<p><b>Payment Method:</b> " + paymentMethod + "</p>");
        writer.println("<p><b>Special Requirements:</b> " + specialRequirements + "</p>");
        writer.println("<p><b>Identity Proof:</b> " + identityProof + "</p>");
        writer.println("<p><b>Comments:</b> " + comments + "</p>");

        writer.println("<hr>");
        writer.println("<h5 class='text-primary'>Uploaded Document</h5>");
        writer.println("<p><b>File Name:</b> " + fileName + "</p>");
        writer.println("<p><b>Saved Location:</b> " + filePath + "</p>");

        writer.println("<div class='text-center mt-4'>");
        writer.println("<a href='HotelBooking.html' class='btn btn-primary'>Back to Booking Form</a>");
        writer.println("</div>");

        writer.println("</div>");
        writer.println("</div>");
        writer.println("</div>");
        writer.println("</body>");
        writer.println("</html>");

        writer.close();
    }
}
