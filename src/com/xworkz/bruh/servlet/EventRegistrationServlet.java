
package com.xworkz.bruh.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/eventRegistration")
public class EventRegistrationServlet extends GenericServlet {

    @Override
    public void service(ServletRequest request, ServletResponse response)
            throws ServletException, IOException {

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

        response.setContentType("text/html");

        PrintWriter writer = response.getWriter();
        writer.println("<html><body>");
        writer.println("<h2>Event Registration Submitted Successfully!</h2>");
        writer.println("</body></html>");
    }
}
