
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

@WebServlet("/contact")
@MultipartConfig(
        maxFileSize = 5242880,
        maxRequestSize = 10485760
)
public class ContactServlet extends GenericServlet {

    @Override
    public void service(ServletRequest request, ServletResponse response)
            throws ServletException, IOException {

        // Receiving values from HTML form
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

        // Receiving uploaded file
        HttpServletRequest httpRequest = (HttpServletRequest) request;

        Part filePart = httpRequest.getPart("contactDocument");

        String fileName = "No file uploaded";
        String savedPath = "Not available";

        // Local folder path
        String uploadPath = "D:/uploads/contact";

        if (filePart != null && filePart.getSize() > 0) {

            // Getting original file name
            String originalFileName =
                    new File(filePart.getSubmittedFileName()).getName();

            // Checking file extension
            String lowerFileName = originalFileName.toLowerCase();

            if (!(lowerFileName.endsWith(".pdf")
                    || lowerFileName.endsWith(".jpg")
                    || lowerFileName.endsWith(".jpeg")
                    || lowerFileName.endsWith(".png")
                    || lowerFileName.endsWith(".docx")
                    || lowerFileName.endsWith(".txt"))) {

                response.setContentType("text/html;charset=UTF-8");

                PrintWriter writer = response.getWriter();
                writer.println("<h3>Invalid file type. Please upload PDF, JPG, JPEG, PNG, DOCX or TXT.</h3>");
                writer.close();
                return;
            }

            // Creating folder if it does not exist
            File folder = new File(uploadPath);

            if (!folder.exists()) {
                folder.mkdirs();
            }

            // Creating unique file name to avoid overwriting
            fileName = System.currentTimeMillis() + "_" + originalFileName;

            // Complete local file path
            File uploadedFile = new File(folder, fileName);

            // Saving uploaded file
            filePart.write(uploadedFile.getAbsolutePath());

            savedPath = uploadedFile.getAbsolutePath();
        }

        // Printing submitted values in console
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
        System.out.println("Uploaded File: " + fileName);
        System.out.println("Saved Path: " + savedPath);

        // Setting response content type
        response.setContentType("text/html;charset=UTF-8");

        // Creating response using PrintWriter
        PrintWriter writer = response.getWriter();

        writer.println("<!DOCTYPE html>");
        writer.println("<html lang='en'>");
        writer.println("<head>");
        writer.println("<meta charset='UTF-8'>");
        writer.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        writer.println("<title>Contact Information Response</title>");

        // Bootstrap CSS
        writer.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css' rel='stylesheet'>");

        writer.println("</head>");
        writer.println("<body class='bg-light'>");

        writer.println("<div class='container mt-5 mb-5'>");
        writer.println("<div class='card shadow'>");

        writer.println("<div class='card-header bg-primary text-white text-center'>");
        writer.println("<h2>Contact Information Submitted Successfully</h2>");
        writer.println("</div>");

        writer.println("<div class='card-body'>");
        writer.println("<h4 class='text-success mb-4'>Submitted Contact Details</h4>");

        writer.println("<table class='table table-bordered table-striped'>");

        writer.println("<tr><th>First Name</th><td>" + escapeHtml(firstName) + "</td></tr>");
        writer.println("<tr><th>Last Name</th><td>" + escapeHtml(lastName) + "</td></tr>");
        writer.println("<tr><th>Email</th><td>" + escapeHtml(email) + "</td></tr>");
        writer.println("<tr><th>Mobile</th><td>" + escapeHtml(mobile) + "</td></tr>");
        writer.println("<tr><th>Alternate Mobile</th><td>" + escapeHtml(alternateMobile) + "</td></tr>");
        writer.println("<tr><th>Date of Birth</th><td>" + escapeHtml(dob) + "</td></tr>");
        writer.println("<tr><th>Gender</th><td>" + escapeHtml(gender) + "</td></tr>");
        writer.println("<tr><th>Address</th><td>" + escapeHtml(address) + "</td></tr>");
        writer.println("<tr><th>City</th><td>" + escapeHtml(city) + "</td></tr>");
        writer.println("<tr><th>State</th><td>" + escapeHtml(state) + "</td></tr>");
        writer.println("<tr><th>Country</th><td>" + escapeHtml(country) + "</td></tr>");
        writer.println("<tr><th>Pincode</th><td>" + escapeHtml(pincode) + "</td></tr>");
        writer.println("<tr><th>Occupation</th><td>" + escapeHtml(occupation) + "</td></tr>");
        writer.println("<tr><th>Company Name</th><td>" + escapeHtml(company) + "</td></tr>");
        writer.println("<tr><th>Comments</th><td>" + escapeHtml(comments) + "</td></tr>");
        writer.println("<tr><th>Uploaded File</th><td>" + escapeHtml(fileName) + "</td></tr>");
        writer.println("<tr><th>Saved Location</th><td>" + escapeHtml(savedPath) + "</td></tr>");

        writer.println("</table>");

        writer.println("<a href='Contact.html' class='btn btn-primary'>Back to Contact Form</a>");
        writer.println("<a href='FormsDashboard.html' class='btn btn-secondary ms-2'>Back to Dashboard</a>");

        writer.println("</div>");
        writer.println("</div>");
        writer.println("</div>");

        writer.println("</body>");
        writer.println("</html>");

        writer.close();
    }

    // Escaping user input before displaying it in HTML
    private String escapeHtml(String value) {

        if (value == null) {
            return "";
        }

        return value.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
}
