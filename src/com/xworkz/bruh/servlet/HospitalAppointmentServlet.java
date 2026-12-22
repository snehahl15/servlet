
package com.xworkz.bruh.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;

@WebServlet("/hospitalAppointment")
@MultipartConfig
public class HospitalAppointmentServlet extends GenericServlet {

    @Override
    public void service(ServletRequest request, ServletResponse response)
            throws ServletException, IOException {

        String patientName = request.getParameter("patientName");
        String age = request.getParameter("age");
        String gender = request.getParameter("gender");
        String email = request.getParameter("email");
        String mobile = request.getParameter("mobile");
        String bloodGroup = request.getParameter("bloodGroup");
        String appointmentDate = request.getParameter("appointmentDate");
        String appointmentTime = request.getParameter("appointmentTime");
        String department = request.getParameter("department");
        String doctorName = request.getParameter("doctorName");
        String hospitalName = request.getParameter("hospitalName");
        String address = request.getParameter("address");
        String city = request.getParameter("city");
        String appointmentType = request.getParameter("appointmentType");
        String symptoms = request.getParameter("symptoms");
        String comments = request.getParameter("comments");

        System.out.println("Patient Name: " + patientName);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Email: " + email);
        System.out.println("Mobile: " + mobile);
        System.out.println("Blood Group: " + bloodGroup);
        System.out.println("Appointment Date: " + appointmentDate);
        System.out.println("Appointment Time: " + appointmentTime);
        System.out.println("Department: " + department);
        System.out.println("Doctor Name: " + doctorName);
        System.out.println("Hospital Name: " + hospitalName);
        System.out.println("Address: " + address);
        System.out.println("City: " + city);
        System.out.println("Appointment Type: " + appointmentType);
        System.out.println("Symptoms: " + symptoms);
        System.out.println("Comments: " + comments);

        response.setContentType("text/html");

        PrintWriter writer = response.getWriter();
        writer.println("<html><body>");
        writer.println("<h2>Hospital Appointment Submitted Successfully!</h2>");
        writer.println("</body></html>");
    }
}
