
package com.xworkz.bruh.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.Part;

@WebServlet("/student")
@MultipartConfig
public class StudentServlet extends GenericServlet {

    @Override
    public void service(ServletRequest request, ServletResponse response)
            throws ServletException, IOException {

        HttpServletRequest httpRequest = (HttpServletRequest) request;

        String studentName = request.getParameter("studentName");
        String email = request.getParameter("email");
        String age = request.getParameter("age");
        String gender = request.getParameter("gender");
        String course = request.getParameter("course");

        // Get uploaded file
        Part filePart = httpRequest.getPart("studentDocument");

        String fileName = "No file uploaded";

        if (filePart != null && filePart.getSize() > 0) {

            String submittedFileName = filePart.getSubmittedFileName();

            // Extract only the file name
            fileName = Paths.get(submittedFileName)
                    .getFileName().toString();

            // Allow only specified extensions
            String extension = fileName.substring(
                    fileName.lastIndexOf(".") + 1).toLowerCase();

            if (!extension.matches("jpeg|jpg|txt|pdf|docx")) {
                throw new ServletException("Invalid file type");
            }

            // Local folder location
            String uploadPath = "D:/uploads/student";

            File directory = new File(uploadPath);

            if (!directory.exists()) {
                directory.mkdirs();
            }

            // Save file in local folder
            Path targetPath = Paths.get(uploadPath, fileName);

            Files.copy(
                    filePart.getInputStream(),
                    targetPath,
                    StandardCopyOption.REPLACE_EXISTING
            );

            System.out.println("File uploaded successfully: " + fileName);
            System.out.println("File location: " + targetPath);
        }

        // Print values in console
        System.out.println("Student Name: " + studentName);
        System.out.println("Email: " + email);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Course: " + course);

        response.setContentType("text/html");

        PrintWriter writer = response.getWriter();

        writer.println("<!DOCTYPE html>");
        writer.println("<html>");
        writer.println("<head>");

        writer.println("<title>Registration Success</title>");

        writer.println("<meta name='viewport' content='width=device-width, initial-scale=1'>");

        writer.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css' rel='stylesheet'>");

        writer.println("</head>");

        writer.println("<body class='bg-light'>");

        writer.println("<div class='container mt-5'>");

        writer.println("<div class='card shadow mx-auto p-4 text-center' style='max-width:500px;'>");

        writer.println("<h2 class='text-success'>Registration Successful!</h2>");

        writer.println("<p class='text-muted'>Your student registration request has been submitted.</p>");

        writer.println("<hr>");

        writer.println("<h5>Student Details</h5>");

        writer.println("<p><b>Name:</b> " + studentName + "</p>");
        writer.println("<p><b>Email:</b> " + email + "</p>");
        writer.println("<p><b>Age:</b> " + age + "</p>");
        writer.println("<p><b>Gender:</b> " + gender + "</p>");
        writer.println("<p><b>Course:</b> " + course + "</p>");

        writer.println("<a href='student.html' class='btn btn-primary mt-3'>Register Another Student</a>");

        writer.println("</div>");
        writer.println("</div>");

        writer.println("</body>");
        writer.println("</html>");
    }
}
