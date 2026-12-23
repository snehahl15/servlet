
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

@WebServlet("/shopping")
@MultipartConfig(
        maxFileSize = 5242880,
        maxRequestSize = 10485760
)
public class ShoppingServlet extends GenericServlet {

    @Override
    public void service(ServletRequest request, ServletResponse response)
            throws ServletException, IOException {

        // Receive customer details
        String customerName = request.getParameter("customerName");
        String email = request.getParameter("email");
        String mobile = request.getParameter("mobile");
        String dob = request.getParameter("dob");
        String gender = request.getParameter("gender");

        // Receive address details
        String address = request.getParameter("address");
        String city = request.getParameter("city");
        String state = request.getParameter("state");
        String pincode = request.getParameter("pincode");

        // Receive product details
        String productName = request.getParameter("productName");
        String category = request.getParameter("category");
        String quantity = request.getParameter("quantity");

        // Receive payment and delivery details
        String paymentMethod = request.getParameter("paymentMethod");
        String deliveryDate = request.getParameter("deliveryDate");
        String deliveryInstructions = request.getParameter("deliveryInstructions");
        String comments = request.getParameter("comments");

        // Receive uploaded product image
        HttpServletRequest httpRequest = (HttpServletRequest) request;

        Part filePart = httpRequest.getPart("productImage");

        String fileName = "No file uploaded";
        String savedPath = "Not available";

        // Local folder path
        String uploadPath = "D:/uploads/shopping";

        if (filePart != null && filePart.getSize() > 0) {

            String originalFileName =
                    new File(filePart.getSubmittedFileName()).getName();

            String lowerFileName = originalFileName.toLowerCase();

            // Validate file extension
            if (!(lowerFileName.endsWith(".jpg")
                    || lowerFileName.endsWith(".jpeg")
                    || lowerFileName.endsWith(".png"))) {

                response.setContentType("text/html;charset=UTF-8");

                PrintWriter writer = response.getWriter();
                writer.println("<h3>Invalid file! Upload JPG, JPEG or PNG only.</h3>");
                writer.close();
                return;
            }

            // Create folder if it does not exist
            File folder = new File(uploadPath);

            if (!folder.exists()) {
                folder.mkdirs();
            }

            // Generate unique filename
            fileName = System.currentTimeMillis() + "_" + originalFileName;

            // Save uploaded file
            File uploadedFile = new File(folder, fileName);

            filePart.write(uploadedFile.getAbsolutePath());

            savedPath = uploadedFile.getAbsolutePath();
        }

        // Print customer details in console
        System.out.println("Customer Name: " + customerName);
        System.out.println("Email: " + email);
        System.out.println("Mobile: " + mobile);
        System.out.println("Date of Birth: " + dob);
        System.out.println("Gender: " + gender);

        // Print address details
        System.out.println("Address: " + address);
        System.out.println("City: " + city);
        System.out.println("State: " + state);
        System.out.println("Pincode: " + pincode);

        // Print product details
        System.out.println("Product Name: " + productName);
        System.out.println("Category: " + category);
        System.out.println("Quantity: " + quantity);

        // Print payment and delivery details
        System.out.println("Payment Method: " + paymentMethod);
        System.out.println("Delivery Date: " + deliveryDate);
        System.out.println("Delivery Instructions: " + deliveryInstructions);
        System.out.println("Comments: " + comments);

        // Print uploaded file details
        System.out.println("Product Image: " + fileName);
        System.out.println("Saved Path: " + savedPath);

        // Set response content type
        response.setContentType("text/html;charset=UTF-8");

        // Create response writer
        PrintWriter writer = response.getWriter();

        // Generate Bootstrap response page
        writer.println("<!DOCTYPE html>");
        writer.println("<html lang='en'>");
        writer.println("<head>");
        writer.println("<meta charset='UTF-8'>");
        writer.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        writer.println("<title>Shopping Order Response</title>");

        writer.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css' rel='stylesheet'>");
        writer.println("</head>");

        writer.println("<body class='bg-light'>");
        writer.println("<div class='container mt-5 mb-5'>");
        writer.println("<div class='card shadow'>");

        writer.println("<div class='card-header bg-success text-white text-center'>");
        writer.println("<h3>Shopping Order Submitted Successfully!</h3>");
        writer.println("</div>");

        writer.println("<div class='card-body'>");

        writer.println("<h5 class='text-primary mb-3'>Customer Details</h5>");

        writer.println("<p><b>Customer Name:</b> " + escapeHtml(customerName) + "</p>");
        writer.println("<p><b>Email:</b> " + escapeHtml(email) + "</p>");
        writer.println("<p><b>Mobile:</b> " + escapeHtml(mobile) + "</p>");
        writer.println("<p><b>Date of Birth:</b> " + escapeHtml(dob) + "</p>");
        writer.println("<p><b>Gender:</b> " + escapeHtml(gender) + "</p>");

        writer.println("<hr>");

        writer.println("<h5 class='text-primary mb-3'>Address Details</h5>");

        writer.println("<p><b>Address:</b> " + escapeHtml(address) + "</p>");
        writer.println("<p><b>City:</b> " + escapeHtml(city) + "</p>");
        writer.println("<p><b>State:</b> " + escapeHtml(state) + "</p>");
        writer.println("<p><b>Pincode:</b> " + escapeHtml(pincode) + "</p>");

        writer.println("<hr>");

        writer.println("<h5 class='text-primary mb-3'>Product Details</h5>");

        writer.println("<p><b>Product Name:</b> " + escapeHtml(productName) + "</p>");
        writer.println("<p><b>Category:</b> " + escapeHtml(category) + "</p>");
        writer.println("<p><b>Quantity:</b> " + escapeHtml(quantity) + "</p>");
        writer.println("<p><b>Product Image:</b> " + escapeHtml(fileName) + "</p>");
        writer.println("<p><b>Saved Path:</b> " + escapeHtml(savedPath) + "</p>");

        writer.println("<hr>");

        writer.println("<h5 class='text-primary mb-3'>Payment & Delivery Details</h5>");

        writer.println("<p><b>Payment Method:</b> " + escapeHtml(paymentMethod) + "</p>");
        writer.println("<p><b>Delivery Date:</b> " + escapeHtml(deliveryDate) + "</p>");
        writer.println("<p><b>Delivery Instructions:</b> " + escapeHtml(deliveryInstructions) + "</p>");
        writer.println("<p><b>Comments:</b> " + escapeHtml(comments) + "</p>");

        writer.println("<div class='text-center mt-4'>");
        writer.println("<a href='Shopping.html' class='btn btn-primary'>Back to Shopping Form</a>");
        writer.println("<a href='FormsDashboard.html' class='btn btn-secondary ms-2'>Back to Dashboard</a>");
        writer.println("</div>");

        writer.println("</div>");
        writer.println("</div>");
        writer.println("</div>");

        writer.println("</body>");
        writer.println("</html>");

        writer.close();
    }

    // Escape user input before displaying it in HTML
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
