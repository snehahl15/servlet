package com.xworkz.bruh.servlet;

import javax.servlet.GenericServlet;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/contact")
public class ContactServlet extends GenericServlet {

    @Override
    public void service(ServletRequest request, ServletResponse response)
            throws ServletException, IOException {

        // Getting values from HTML form

        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        String email = request.getParameter("email");
        String mobile = request.getParameter("mobile");
        String alternateMobile = request.getParameter("alternateMobile");
        String dob = request.getParameter("dob");
        String gender = request.getParameter("gender");
        String address = request.getParameter("address");
        String city = request.getParameter("city");
        String state = request.getParameter("state");
        String country = request.getParameter("country");
        String pincode = request.getParameter("pincode");
        String occupation = request.getParameter("occupation");
        String company = request.getParameter("company");
        String comments = request.getParameter("comments");

        // Printing all fields in IntelliJ console

        System.out.println("===== Contact Information =====");

        System.out.println("First Name: " + firstName);
        System.out.println("Last Name: " + lastName);
        System.out.println("Email: " + email);
        System.out.println("Mobile: " + mobile);
        System.out.println("Alternate Mobile: " + alternateMobile);
        System.out.println("Date of Birth: " + dob);
        System.out.println("Gender: " + gender);
        System.out.println("Address: " + address);
        System.out.println("City: " + city);
        System.out.println("State: " + state);
        System.out.println("Country: " + country);
        System.out.println("Pincode: " + pincode);
        System.out.println("Occupation: " + occupation);
        System.out.println("Company: " + company);
        System.out.println("Comments: " + comments);

        System.out.println("===============================");

        // Sending success message to Chrome

        response.setContentType("text/html");

        PrintWriter writer = response.getWriter();

        writer.println("<html>");
        writer.println("<head><title>Success</title></head>");
        writer.println("<body>");
        writer.println("<h2>Contact Information Submitted Successfully!</h2>");
        writer.println("</body>");
        writer.println("</html>");
    }
}
