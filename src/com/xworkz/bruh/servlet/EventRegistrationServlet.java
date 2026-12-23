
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

@WebServlet("/eventRegistration")
@MultipartConfig(
        maxFileSize = 5242880,
        maxRequestSize = 10485760
)
public class EventRegistrationServlet extends GenericServlet {

    @Override
    public void service(ServletRequest request, ServletResponse response)
            throws ServletException, IOException {

        // Receiving values from HTML form
        String participantName = request.getParameter("participantName");
        String email = request.getParameter("email");
        String mobile = request.getParameter("mobile");
        String age = request.getParameter("age");
        String gender = request.getParameter("gender");
        String eventName = request.getParameter("eventName");
        String eventCategory = request.getParameter("eventCategory");
        String eventDate = request.getParameter("eventDate");
        String eventTime = request.getParameter("eventTime");
        String venue = request.getParameter("venue");
        String city = request.getParameter("city");
        String organizationName = request.getParameter("organizationName");
        String numberOfParticipants = request.getParameter("numberOfParticipants");
        String ticketType = request.getParameter("ticketType");
        String foodPreference = request.getParameter("foodPreference");
        String comments = request.getParameter("comments");

        // Receiving uploaded file
        HttpServletRequest httpRequest = (HttpServletRequest) request;

        Part filePart = httpRequest.getPart("participantDocument");

        String fileName = "No file uploaded";
        String filePath = "Not available";

        // Local folder path
        String uploadPath = "D:/uploads/eventRegistration";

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

            // Avoid overwriting files with the same name
            fileName = System.currentTimeMillis() + "_" + originalFileName;

            File uploadedFile = new File(folder, fileName);

            filePart.write(uploadedFile.getAbsolutePath());

            filePath = uploadedFile.getAbsolutePath();
        }

        // Printing submitted values in console
        System.out.println("Participant Name: " + participantName);
        System.out.println("Email: " + email);
        System.out.println("Mobile: " + mobile);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Event Name: " + eventName);
        System.out.println("Event Category: " + eventCategory);
        System.out.println("Event Date: " + eventDate);
        System.out.println("Event Time: " + eventTime);
        System.out.println("Venue: " + venue);
        System.out.println("City: " + city);
        System.out.println("Organization Name: " + organizationName);
        System.out.println("Number of Participants: " + numberOfParticipants);
        System.out.println("Ticket Type: " + ticketType);
        System.out.println("Food Preference: " + foodPreference);
        System.out.println("Comments: " + comments);
        System.out.println("Uploaded File: " + fileName);
        System.out.println("Local File Path: " + filePath);

        // Setting response content type
        response.setContentType("text/html;charset=UTF-8");

        PrintWriter writer = response.getWriter();

        writer.println("<!DOCTYPE html>");
        writer.println("<html>");
        writer.println("<head>");
        writer.println("<title>Event Registration Response</title>");
        writer.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");
        writer.println("</head>");

        writer.println("<body class='bg-light'>");
        writer.println("<div class='container mt-5'>");
        writer.println("<div class='card shadow'>");

        writer.println("<div class='card-header bg-primary text-white text-center'>");
        writer.println("<h2>Event Registration Successful</h2>");
        writer.println("</div>");

        writer.println("<div class='card-body'>");
        writer.println("<h4 class='text-success mb-4'>Submitted Registration Details</h4>");

        writer.println("<table class='table table-bordered table-striped'>");

        writer.println("<tr><th>Participant Name</th><td>" + participantName + "</td></tr>");
        writer.println("<tr><th>Email</th><td>" + email + "</td></tr>");
        writer.println("<tr><th>Mobile</th><td>" + mobile + "</td></tr>");
        writer.println("<tr><th>Age</th><td>" + age + "</td></tr>");
        writer.println("<tr><th>Gender</th><td>" + gender + "</td></tr>");
        writer.println("<tr><th>Event Name</th><td>" + eventName + "</td></tr>");
        writer.println("<tr><th>Event Category</th><td>" + eventCategory + "</td></tr>");
        writer.println("<tr><th>Event Date</th><td>" + eventDate + "</td></tr>");
        writer.println("<tr><th>Event Time</th><td>" + eventTime + "</td></tr>");
        writer.println("<tr><th>Venue</th><td>" + venue + "</td></tr>");
        writer.println("<tr><th>City</th><td>" + city + "</td></tr>");
        writer.println("<tr><th>Organization Name</th><td>" + organizationName + "</td></tr>");
        writer.println("<tr><th>Number of Participants</th><td>" + numberOfParticipants + "</td></tr>");
        writer.println("<tr><th>Ticket Type</th><td>" + ticketType + "</td></tr>");
        writer.println("<tr><th>Food Preference</th><td>" + foodPreference + "</td></tr>");
        writer.println("<tr><th>Comments</th><td>" + comments + "</td></tr>");
        writer.println("<tr><th>Uploaded Document</th><td>" + fileName + "</td></tr>");
        writer.println("<tr><th>Saved File Path</th><td>" + filePath + "</td></tr>");

        writer.println("</table>");

        writer.println("<a href='EventRegistration.html' class='btn btn-primary'>Back to Registration</a>");
        writer.println("<a href='FormsDashboard.html' class='btn btn-secondary ms-2'>Dashboard</a>");

        writer.println("</div>");
        writer.println("</div>");
        writer.println("</div>");
        writer.println("</body>");
        writer.println("</html>");

        writer.close();
    }
}
