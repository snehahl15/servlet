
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

@WebServlet("/travelBooking")
@MultipartConfig(
        maxFileSize = 5242880,
        maxRequestSize = 10485760
)
public class TravelBookingServlet extends GenericServlet {

    @Override
    public void service(ServletRequest request, ServletResponse response)
            throws ServletException, IOException {

        // Receiving values from HTML form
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

        // Receiving uploaded ID proof
        HttpServletRequest httpRequest = (HttpServletRequest) request;

        Part filePart = httpRequest.getPart("travelerDocument");

        String fileName = "No file uploaded";
        String filePath = "Not available";

        // Local folder path
        String uploadPath = "D:/uploads/travelBooking";

        if (filePart != null && filePart.getSize() > 0) {

            String originalFileName =
                    new File(filePart.getSubmittedFileName()).getName();

            String extension = "";

            int dotIndex = originalFileName.lastIndexOf(".");

            if (dotIndex >= 0) {
                extension = originalFileName.substring(dotIndex).toLowerCase();
            }

            if (!extension.equals(".pdf")
                    && !extension.equals(".jpg")
                    && !extension.equals(".jpeg")
                    && !extension.equals(".png")
                    && !extension.equals(".docx")
                    && !extension.equals(".txt")) {

                throw new ServletException("Invalid file format");
            }

            File folder = new File(uploadPath);

            if (!folder.exists()) {
                folder.mkdirs();
            }

            // Adding timestamp to avoid overwriting files
            fileName = System.currentTimeMillis() + "_" + originalFileName;

            File uploadedFile = new File(folder, fileName);

            filePart.write(uploadedFile.getAbsolutePath());

            filePath = uploadedFile.getAbsolutePath();
        }

        // Printing submitted values in console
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
        System.out.println("Uploaded File: " + fileName);
        System.out.println("Local File Path: " + filePath);

        // Sending Bootstrap response to browser
        response.setContentType("text/html;charset=UTF-8");

        PrintWriter writer = response.getWriter();

        writer.println("<!DOCTYPE html>");
        writer.println("<html>");
        writer.println("<head>");
        writer.println("<title>Travel Booking Response</title>");
        writer.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");
        writer.println("</head>");

        writer.println("<body class='bg-light'>");
        writer.println("<div class='container mt-5'>");
        writer.println("<div class='card shadow'>");

        writer.println("<div class='card-header bg-success text-white text-center'>");
        writer.println("<h2>Travel Booking Submitted Successfully!</h2>");
        writer.println("</div>");

        writer.println("<div class='card-body'>");
        writer.println("<table class='table table-bordered table-striped'>");

        writer.println("<tr><th>Traveler Name</th><td>" + travelerName + "</td></tr>");
        writer.println("<tr><th>Email</th><td>" + email + "</td></tr>");
        writer.println("<tr><th>Mobile</th><td>" + mobile + "</td></tr>");
        writer.println("<tr><th>Alternate Mobile</th><td>" + alternateMobile + "</td></tr>");
        writer.println("<tr><th>Date of Birth</th><td>" + dateOfBirth + "</td></tr>");
        writer.println("<tr><th>Gender</th><td>" + gender + "</td></tr>");
        writer.println("<tr><th>Departure City</th><td>" + departureCity + "</td></tr>");
        writer.println("<tr><th>Destination City</th><td>" + destinationCity + "</td></tr>");
        writer.println("<tr><th>Travel Date</th><td>" + travelDate + "</td></tr>");
        writer.println("<tr><th>Return Date</th><td>" + returnDate + "</td></tr>");
        writer.println("<tr><th>Travel Mode</th><td>" + travelMode + "</td></tr>");
        writer.println("<tr><th>Number of Travelers</th><td>" + numberOfTravelers + "</td></tr>");
        writer.println("<tr><th>Class Type</th><td>" + classType + "</td></tr>");
        writer.println("<tr><th>Accommodation Required</th><td>" + accommodationRequired + "</td></tr>");
        writer.println("<tr><th>Special Requirements</th><td>" + specialRequirements + "</td></tr>");
        writer.println("<tr><th>Comments</th><td>" + comments + "</td></tr>");
        writer.println("<tr><th>Uploaded ID Proof</th><td>" + fileName + "</td></tr>");
        writer.println("<tr><th>Saved File Path</th><td>" + filePath + "</td></tr>");

        writer.println("</table>");

        writer.println("<div class='text-center'>");
        writer.println("<a href='TravelBooking.html' class='btn btn-primary'>Back to Form</a>");
        writer.println("<a href='FormsDashboard.html' class='btn btn-secondary ms-2'>Dashboard</a>");
        writer.println("</div>");

        writer.println("</div>");
        writer.println("</div>");
        writer.println("</div>");
        writer.println("</body>");
        writer.println("</html>");

        writer.close();
    }
}
