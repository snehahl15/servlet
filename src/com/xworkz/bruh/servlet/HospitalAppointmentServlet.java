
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

@WebServlet("/hospitalAppointment")
@MultipartConfig(
        maxFileSize = 5242880,
        maxRequestSize = 10485760
)
public class HospitalAppointmentServlet extends GenericServlet {

    @Override
    public void service(ServletRequest request, ServletResponse response)
            throws ServletException, IOException {

        // Receive patient details
        String patientName = request.getParameter("patientName");
        String age = request.getParameter("age");
        String gender = request.getParameter("gender");
        String email = request.getParameter("email");
        String mobile = request.getParameter("mobile");
        String bloodGroup = request.getParameter("bloodGroup");

        // Receive appointment details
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

        // Convert ServletRequest into HttpServletRequest
        HttpServletRequest httpRequest = (HttpServletRequest) request;

        // Receive uploaded medical report
        Part filePart = httpRequest.getPart("medicalReport");

        String fileName = "No file uploaded";
        String filePath = "Not available";

        if (filePart != null && filePart.getSize() > 0) {

            // Local folder path
            String uploadPath = "D:/uploads/hospitalAppointment";

            // Create folder if it does not exist
            File folder = new File(uploadPath);

            if (!folder.exists()) {
                folder.mkdirs();
            }

            // Get uploaded file name
            fileName = new File(filePart.getSubmittedFileName()).getName();

            // Save medical report
            filePart.write(uploadPath + File.separator + fileName);

            filePath = uploadPath + File.separator + fileName;
        }

        // Print patient details in console
        System.out.println("Patient Name: " + patientName);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Email: " + email);
        System.out.println("Mobile: " + mobile);
        System.out.println("Blood Group: " + bloodGroup);

        // Print appointment details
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

        // Print uploaded file details
        System.out.println("Medical Report Name: " + fileName);
        System.out.println("Medical Report Path: " + filePath);

        // Set response content type
        response.setContentType("text/html;charset=UTF-8");

        PrintWriter writer = response.getWriter();

        // Bootstrap response page
        writer.println("<!DOCTYPE html>");
        writer.println("<html lang='en'>");

        writer.println("<head>");
        writer.println("<meta charset='UTF-8'>");
        writer.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        writer.println("<title>Hospital Appointment Response</title>");

        writer.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");
        writer.println("</head>");

        writer.println("<body class='bg-light'>");

        writer.println("<div class='container mt-5 mb-5'>");
        writer.println("<div class='card shadow'>");

        // Success heading
        writer.println("<div class='card-header bg-success text-white text-center'>");
        writer.println("<h3>Hospital Appointment Submitted Successfully!</h3>");
        writer.println("</div>");

        writer.println("<div class='card-body'>");

        // Patient details
        writer.println("<h5 class='text-primary mb-3'>Patient Details</h5>");

        writer.println("<p><b>Patient Name:</b> " + patientName + "</p>");
        writer.println("<p><b>Age:</b> " + age + "</p>");
        writer.println("<p><b>Gender:</b> " + gender + "</p>");
        writer.println("<p><b>Email:</b> " + email + "</p>");
        writer.println("<p><b>Mobile:</b> " + mobile + "</p>");
        writer.println("<p><b>Blood Group:</b> " + bloodGroup + "</p>");

        writer.println("<hr>");

        // Appointment details
        writer.println("<h5 class='text-primary mb-3'>Appointment Details</h5>");

        writer.println("<p><b>Appointment Date:</b> " + appointmentDate + "</p>");
        writer.println("<p><b>Appointment Time:</b> " + appointmentTime + "</p>");
        writer.println("<p><b>Department:</b> " + department + "</p>");
        writer.println("<p><b>Doctor Name:</b> " + doctorName + "</p>");
        writer.println("<p><b>Hospital Name:</b> " + hospitalName + "</p>");
        writer.println("<p><b>Address:</b> " + address + "</p>");
        writer.println("<p><b>City:</b> " + city + "</p>");
        writer.println("<p><b>Appointment Type:</b> " + appointmentType + "</p>");
        writer.println("<p><b>Symptoms:</b> " + symptoms + "</p>");
        writer.println("<p><b>Comments:</b> " + comments + "</p>");

        writer.println("<hr>");

        // Medical report details
        writer.println("<h5 class='text-primary mb-3'>Medical Report</h5>");

        writer.println("<p><b>File Name:</b> " + fileName + "</p>");
        writer.println("<p><b>Saved Location:</b> " + filePath + "</p>");

        // Back button
        writer.println("<div class='text-center mt-4'>");
        writer.println("<a href='HospitalAppointment.html' class='btn btn-primary'>Back to Appointment Form</a>");
        writer.println("</div>");

        writer.println("</div>");
        writer.println("</div>");
        writer.println("</div>");

        writer.println("</body>");
        writer.println("</html>");

        writer.close();
    }
}
