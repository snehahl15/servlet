
package com.xworkz.bruh.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;

@WebServlet("/jobApplication")
@MultipartConfig
public class JobApplicationServlet extends GenericServlet {

    @Override
    public void service(ServletRequest request, ServletResponse response)
            throws ServletException, IOException {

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

        response.setContentType("text/html");

        PrintWriter writer = response.getWriter();
        writer.println("<html><body>");
        writer.println("<h2>Job Application Submitted Successfully!</h2>");
        writer.println("</body></html>");
    }
}
