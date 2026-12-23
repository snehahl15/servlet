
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
import javax.servlet.http.Part;
import javax.servlet.http.HttpServletRequest;

@WebServlet("/jobApplication")
@MultipartConfig(
        maxFileSize = 5242880,
        maxRequestSize = 10485760
)
public class JobApplicationServlet extends GenericServlet {

    @Override
    public void service(ServletRequest request,
                        ServletResponse response)
            throws ServletException, IOException {

        // Receiving form parameters

        String fullName = request.getParameter("fullName");
        String email = request.getParameter("email");
        String mobile = request.getParameter("mobile");
        String dob = request.getParameter("dob");
        String gender = request.getParameter("gender");
        String qualification = request.getParameter("qualification");
        String collegeName = request.getParameter("collegeName");
        String graduationYear = request.getParameter("graduationYear");
        String jobRole = request.getParameter("jobRole");
        String experience = request.getParameter("experience");
        String skills = request.getParameter("skills");
        String expectedSalary = request.getParameter("expectedSalary");
        String location = request.getParameter("location");
        String resumeLink = request.getParameter("resumeLink");
        String availability = request.getParameter("availability");
        String comments = request.getParameter("comments");

        // Receiving uploaded resume information

        HttpServletRequest httpRequest = (HttpServletRequest) request;

        Part filePart = httpRequest.getPart("resume");

        String fileName = "No file uploaded";
        String filePath = "Not applicable";

        if (filePart != null && filePart.getSize() > 0) {

            // Local folder path
            String uploadPath = "D:/uploads/jobApplication";

            // Creating folder if it does not exist
            File folder = new File(uploadPath);

            if (!folder.exists()) {
                folder.mkdirs();
            }

            // Getting uploaded file name
            fileName = new File(filePart.getSubmittedFileName()).getName();

            // Complete file path
            filePath = uploadPath + File.separator + fileName;

            // Saving uploaded resume
            filePart.write(filePath);

            System.out.println("Resume saved successfully!");
            System.out.println("Resume Path: " + filePath);
        }

        // Printing received values in console

        System.out.println("Full Name: " + fullName);
        System.out.println("Email: " + email);
        System.out.println("Mobile: " + mobile);
        System.out.println("Date of Birth: " + dob);
        System.out.println("Gender: " + gender);
        System.out.println("Qualification: " + qualification);
        System.out.println("College Name: " + collegeName);
        System.out.println("Graduation Year: " + graduationYear);
        System.out.println("Job Role: " + jobRole);
        System.out.println("Experience: " + experience);
        System.out.println("Skills: " + skills);
        System.out.println("Expected Salary: " + expectedSalary);
        System.out.println("Current Location: " + location);
        System.out.println("Resume Link: " + resumeLink);
        System.out.println("Availability: " + availability);
        System.out.println("Comments: " + comments);
        System.out.println("Uploaded Resume: " + fileName);

        // Sending response to browser

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter writer = response.getWriter();

        writer.println("<!DOCTYPE html>");
        writer.println("<html lang='en'>");

        writer.println("<head>");
        writer.println("<meta charset='UTF-8'>");
        writer.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        writer.println("<title>Job Application Response</title>");

        // Bootstrap CSS
        writer.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");

        writer.println("</head>");

        writer.println("<body class='bg-light'>");

        writer.println("<div class='container mt-5 mb-5'>");

        writer.println("<div class='card shadow p-4'>");

        // Success message
        writer.println("<div class='alert alert-success text-center'>");
        writer.println("<h2>Job Application Submitted Successfully!</h2>");
        writer.println("</div>");

        // Displaying applicant details
        writer.println("<h4 class='mb-3'>Applicant Details</h4>");

        writer.println("<p><b>Full Name:</b> " + fullName + "</p>");
        writer.println("<p><b>Email:</b> " + email + "</p>");
        writer.println("<p><b>Mobile:</b> " + mobile + "</p>");
        writer.println("<p><b>Date of Birth:</b> " + dob + "</p>");
        writer.println("<p><b>Gender:</b> " + gender + "</p>");
        writer.println("<p><b>Qualification:</b> " + qualification + "</p>");
        writer.println("<p><b>College Name:</b> " + collegeName + "</p>");
        writer.println("<p><b>Graduation Year:</b> " + graduationYear + "</p>");
        writer.println("<p><b>Job Role:</b> " + jobRole + "</p>");
        writer.println("<p><b>Experience:</b> " + experience + "</p>");
        writer.println("<p><b>Skills:</b> " + skills + "</p>");
        writer.println("<p><b>Expected Salary:</b> " + expectedSalary + "</p>");
        writer.println("<p><b>Current Location:</b> " + location + "</p>");
        writer.println("<p><b>Resume Link:</b> " + resumeLink + "</p>");
        writer.println("<p><b>Availability:</b> " + availability + "</p>");
        writer.println("<p><b>Comments:</b> " + comments + "</p>");
        writer.println("<p><b>Uploaded Resume:</b> " + fileName + "</p>");
        writer.println("<p><b>Saved File Path:</b> " + filePath + "</p>");

        // Back button
        writer.println("<div class='text-center mt-3'>");
        writer.println("<a href='JobApplication.html' class='btn btn-primary'>Back to Application</a>");
        writer.println("</div>");

        writer.println("</div>");
        writer.println("</div>");

        writer.println("</body>");
        writer.println("</html>");
    }
}
