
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

@WebServlet("/courseEnrollment")
@MultipartConfig(
        maxFileSize = 5242880,
        maxRequestSize = 10485760
)
public class CourseEnrollmentServlet extends GenericServlet {

    @Override
    public void service(ServletRequest request, ServletResponse response)
            throws ServletException, IOException {

        // Receiving values from the HTML form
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

        // Receiving uploaded file
        HttpServletRequest httpRequest = (HttpServletRequest) request;

        Part filePart = httpRequest.getPart("studentDocument");

        String fileName = "No file uploaded";
        String filePath = "Not available";

        // Local file upload path
        String uploadPath = "D:/uploads/courseEnrollment";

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

        // Printing submitted values in the console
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
        System.out.println("Uploaded File: " + fileName);
        System.out.println("Local File Path: " + filePath);

        // Setting response content type
        response.setContentType("text/html;charset=UTF-8");

        // Creating response using PrintWriter
        PrintWriter writer = response.getWriter();

        writer.println("<!DOCTYPE html>");
        writer.println("<html>");
        writer.println("<head>");
        writer.println("<title>Course Enrollment Response</title>");
        writer.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");
        writer.println("</head>");

        writer.println("<body class='bg-light'>");
        writer.println("<div class='container mt-5'>");
        writer.println("<div class='card shadow'>");

        writer.println("<div class='card-header bg-primary text-white text-center'>");
        writer.println("<h2>Course Enrollment Successful</h2>");
        writer.println("</div>");

        writer.println("<div class='card-body'>");
        writer.println("<h4 class='text-success mb-4'>Submitted Enrollment Details</h4>");

        writer.println("<table class='table table-bordered table-striped'>");

        writer.println("<tr><th>Student Name</th><td>" + studentName + "</td></tr>");
        writer.println("<tr><th>Email</th><td>" + email + "</td></tr>");
        writer.println("<tr><th>Mobile</th><td>" + mobile + "</td></tr>");
        writer.println("<tr><th>Date of Birth</th><td>" + dob + "</td></tr>");
        writer.println("<tr><th>Gender</th><td>" + gender + "</td></tr>");
        writer.println("<tr><th>Qualification</th><td>" + qualification + "</td></tr>");
        writer.println("<tr><th>College Name</th><td>" + collegeName + "</td></tr>");
        writer.println("<tr><th>Course Name</th><td>" + courseName + "</td></tr>");
        writer.println("<tr><th>Course Duration</th><td>" + courseDuration + "</td></tr>");
        writer.println("<tr><th>Learning Mode</th><td>" + learningMode + "</td></tr>");
        writer.println("<tr><th>Preferred Batch</th><td>" + preferredBatch + "</td></tr>");
        writer.println("<tr><th>Enrollment Date</th><td>" + enrollmentDate + "</td></tr>");
        writer.println("<tr><th>City</th><td>" + city + "</td></tr>");
        writer.println("<tr><th>Payment Method</th><td>" + paymentMethod + "</td></tr>");
        writer.println("<tr><th>Programming Knowledge</th><td>" + programmingKnowledge + "</td></tr>");
        writer.println("<tr><th>Comments</th><td>" + comments + "</td></tr>");
        writer.println("<tr><th>Uploaded Document</th><td>" + fileName + "</td></tr>");
        writer.println("<tr><th>Saved File Path</th><td>" + filePath + "</td></tr>");

        writer.println("</table>");

        writer.println("<a href='CourseEnrollment.html' class='btn btn-primary'>Back to Enrollment</a>");
        writer.println("<a href='FormsDashboard.html' class='btn btn-secondary ms-2'>Dashboard</a>");

        writer.println("</div>");
        writer.println("</div>");
        writer.println("</div>");
        writer.println("</body>");
        writer.println("</html>");

        writer.close();
    }
}
