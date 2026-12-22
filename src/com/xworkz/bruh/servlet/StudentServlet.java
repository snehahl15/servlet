
package com.xworkz.bruh.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;

@WebServlet("/student")
@MultipartConfig
public class StudentServlet extends GenericServlet {

    @Override
    public void service(ServletRequest request, ServletResponse response)
            throws ServletException, IOException {

        String studentName = request.getParameter("studentName");
        String fatherName = request.getParameter("fatherName");
        String motherName = request.getParameter("motherName");
        String email = request.getParameter("studentEmail");
        String mobile = request.getParameter("studentMobile");
        String dob = request.getParameter("studentDob");
        String gender = request.getParameter("studentGender");
        String course = request.getParameter("course");
        String department = request.getParameter("department");
        String college = request.getParameter("college");
        String registerNumber = request.getParameter("registerNumber");
        String semester = request.getParameter("semester");
        String percentage = request.getParameter("percentage");
        String address = request.getParameter("studentAddress");
        String city = request.getParameter("studentCity");
        String comments = request.getParameter("studentComments");

        System.out.println("Student Name: " + studentName);
        System.out.println("Father Name: " + fatherName);
        System.out.println("Mother Name: " + motherName);
        System.out.println("Email: " + email);
        System.out.println("Mobile: " + mobile);
        System.out.println("Date of Birth: " + dob);
        System.out.println("Gender: " + gender);
        System.out.println("Course: " + course);
        System.out.println("Department: " + department);
        System.out.println("College: " + college);
        System.out.println("Register Number: " + registerNumber);
        System.out.println("Semester: " + semester);
        System.out.println("Percentage: " + percentage);
        System.out.println("Address: " + address);
        System.out.println("City: " + city);
        System.out.println("Comments: " + comments);

        response.setContentType("text/html");

        PrintWriter writer = response.getWriter();
        writer.println("<html><body>");
        writer.println("<h2>Student Registration Submitted Successfully!</h2>");
        writer.println("</body></html>");
    }
}
