
package com.xworkz.bruh.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/courseEnrollment")
public class CourseEnrollmentServlet extends GenericServlet {

    @Override
    public void service(ServletRequest request, ServletResponse response)
            throws ServletException, IOException {

        String studentName = request.getParameter("studentName");
        String email = request.getParameter("email");
        String mobile = request.getParameter("mobile");
        String dob = request.getParameter("dob");
        String gender = request.getParameter("gender");
        String qualification = request.getParameter("qualification");
        String collegeName = request.getParameter("collegeName");
        String courseName = request.getParameter("courseName");
        String courseDuration = request.getParameter("courseDuration");
        String learningMode = request.getParameter("learningMode");
        String preferredBatch = request.getParameter("preferredBatch");
        String enrollmentDate = request.getParameter("enrollmentDate");
        String city = request.getParameter("city");
        String paymentMethod = request.getParameter("paymentMethod");
        String programmingKnowledge = request.getParameter("programmingKnowledge");
        String comments = request.getParameter("comments");

        System.out.println("Student Name: " + studentName);
        System.out.println("Email: " + email);
        System.out.println("Mobile: " + mobile);
        System.out.println("Date of Birth: " + dob);
        System.out.println("Gender: " + gender);
        System.out.println("Qualification: " + qualification);
        System.out.println("College Name: " + collegeName);
        System.out.println("Course Name: " + courseName);
        System.out.println("Course Duration: " + courseDuration);
        System.out.println("Learning Mode: " + learningMode);
        System.out.println("Preferred Batch: " + preferredBatch);
        System.out.println("Enrollment Date: " + enrollmentDate);
        System.out.println("City: " + city);
        System.out.println("Payment Method: " + paymentMethod);
        System.out.println("Programming Knowledge: " + programmingKnowledge);
        System.out.println("Comments: " + comments);

        response.setContentType("text/html");

        PrintWriter writer = response.getWriter();
        writer.println("<html><body>");
        writer.println("<h2>Course Enrollment Submitted Successfully!</h2>");
        writer.println("</body></html>");
    }
}
