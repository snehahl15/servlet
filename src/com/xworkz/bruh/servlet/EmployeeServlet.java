
package com.xworkz.bruh.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/employee")
public class EmployeeServlet extends GenericServlet {

    @Override
    public void service(ServletRequest request, ServletResponse response)
            throws ServletException, IOException {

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

        response.setContentType("text/html");

        PrintWriter writer = response.getWriter();
        writer.println("<html><body>");
        writer.println("<h2>Employee Registration Submitted Successfully!</h2>");
        writer.println("</body></html>");
    }
}
