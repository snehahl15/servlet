
package com.xworkz.bruh.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/employee")
@MultipartConfig
public class EmployeeServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter writer = response.getWriter();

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

        Part filePart = request.getPart("employeeDocument");

        String fileName = "No file uploaded";

        if (filePart != null && filePart.getSize() > 0) {
            fileName = filePart.getSubmittedFileName();
        }

        writer.println("<html><body>");

        writer.println("<h2>Employee Registration Details</h2>");

        writer.println("Employee Name: " + employeeName + "<br>");
        writer.println("Father Name: " + fatherName + "<br>");
        writer.println("Email: " + email + "<br>");
        writer.println("Mobile: " + mobile + "<br>");
        writer.println("Alternate Mobile: " + alternateMobile + "<br>");
        writer.println("Date of Birth: " + dob + "<br>");
        writer.println("Gender: " + gender + "<br>");
        writer.println("Employee ID: " + employeeId + "<br>");
        writer.println("Department: " + department + "<br>");
        writer.println("Designation: " + designation + "<br>");
        writer.println("Joining Date: " + joiningDate + "<br>");
        writer.println("Salary: " + salary + "<br>");
        writer.println("Experience: " + experience + "<br>");
        writer.println("Address: " + address + "<br>");
        writer.println("City: " + city + "<br>");
        writer.println("Comments: " + comments + "<br>");
        writer.println("Uploaded Document: " + fileName + "<br>");

        writer.println("</body></html>");
    }
}
