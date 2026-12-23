
package com.xworkz.bruh.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/employee")
@MultipartConfig(
        maxFileSize = 5242880,
        maxRequestSize = 10485760
)
public class EmployeeServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        // Receiving form parameters

        String employeeName = request.getParameter("employeeName");
        String fatherName = request.getParameter("fatherName");
        String email = request.getParameter("email");
        String mobile = request.getParameter("mobile");
        String alternateMobile = request.getParameter("alternateMobile");
        String dob = request.getParameter("dob");
        String gender = request.getParameter("gender");
        String employeeId = request.getParameter("employeeId");
        String department = request.getParameter("department");
        String designation = request.getParameter("designation");
        String joiningDate = request.getParameter("joiningDate");
        String salary = request.getParameter("salary");
        String experience = request.getParameter("experience");
        String address = request.getParameter("address");
        String city = request.getParameter("city");
        String comments = request.getParameter("comments");

        // Receiving uploaded file information

        Part filePart = request.getPart("employeeDocument");

        String fileName = "No file uploaded";
        String filePath = "Not applicable";

        if (filePart != null && filePart.getSize() > 0) {

            // Local folder path
            String uploadPath = "D:/uploads/employee";

            // Creating folder if it does not exist
            File folder = new File(uploadPath);

            if (!folder.exists()) {
                folder.mkdirs();
            }

            // Getting original file name safely
            fileName = new File(filePart.getSubmittedFileName()).getName();

            // Complete file path
            filePath = uploadPath + File.separator + fileName;

            // Saving uploaded file in local folder
            filePart.write(filePath);

            System.out.println("File saved successfully!");
            System.out.println("File Path: " + filePath);
        }

        // Printing received values in console

        System.out.println("Employee Name: " + employeeName);
        System.out.println("Father Name: " + fatherName);
        System.out.println("Email: " + email);
        System.out.println("Mobile: " + mobile);
        System.out.println("Alternate Mobile: " + alternateMobile);
        System.out.println("Date of Birth: " + dob);
        System.out.println("Gender: " + gender);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Department: " + department);
        System.out.println("Designation: " + designation);
        System.out.println("Joining Date: " + joiningDate);
        System.out.println("Salary: " + salary);
        System.out.println("Experience: " + experience);
        System.out.println("Address: " + address);
        System.out.println("City: " + city);
        System.out.println("Comments: " + comments);
        System.out.println("Uploaded Document: " + fileName);

        // Sending response to browser

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter writer = response.getWriter();

        writer.println("<!DOCTYPE html>");
        writer.println("<html lang='en'>");

        writer.println("<head>");
        writer.println("<meta charset='UTF-8'>");
        writer.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        writer.println("<title>Employee Registration Response</title>");

        // Bootstrap CSS
        writer.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");

        writer.println("</head>");

        writer.println("<body class='bg-light'>");

        writer.println("<div class='container mt-5 mb-5'>");

        writer.println("<div class='card shadow p-4'>");

        // Success message
        writer.println("<div class='alert alert-success text-center'>");
        writer.println("<h2>Employee Registration Submitted Successfully!</h2>");
        writer.println("</div>");

        // Displaying employee details
        writer.println("<h4 class='mb-3'>Employee Details</h4>");

        writer.println("<p><b>Employee Name:</b> " + employeeName + "</p>");
        writer.println("<p><b>Father Name:</b> " + fatherName + "</p>");
        writer.println("<p><b>Email:</b> " + email + "</p>");
        writer.println("<p><b>Mobile:</b> " + mobile + "</p>");
        writer.println("<p><b>Alternate Mobile:</b> " + alternateMobile + "</p>");
        writer.println("<p><b>Date of Birth:</b> " + dob + "</p>");
        writer.println("<p><b>Gender:</b> " + gender + "</p>");
        writer.println("<p><b>Employee ID:</b> " + employeeId + "</p>");
        writer.println("<p><b>Department:</b> " + department + "</p>");
        writer.println("<p><b>Designation:</b> " + designation + "</p>");
        writer.println("<p><b>Joining Date:</b> " + joiningDate + "</p>");
        writer.println("<p><b>Salary:</b> " + salary + "</p>");
        writer.println("<p><b>Experience:</b> " + experience + "</p>");
        writer.println("<p><b>Address:</b> " + address + "</p>");
        writer.println("<p><b>City:</b> " + city + "</p>");
        writer.println("<p><b>Comments:</b> " + comments + "</p>");
        writer.println("<p><b>Uploaded Document:</b> " + fileName + "</p>");
        writer.println("<p><b>Saved File Path:</b> " + filePath + "</p>");

        // Back button
        writer.println("<div class='text-center mt-3'>");
        writer.println("<a href='employee.html' class='btn btn-primary'>Back to Registration</a>");
        writer.println("</div>");

        writer.println("</div>");
        writer.println("</div>");

        writer.println("</body>");
        writer.println("</html>");
    }
}
