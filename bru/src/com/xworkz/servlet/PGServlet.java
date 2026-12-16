
package com.xworkz.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Collection;

@WebServlet(urlPatterns = "/pg")
@MultipartConfig(
        maxFileSize = 5242880,
        maxRequestSize = 5242880
)
public class PGServlet extends HttpServlet {

    public PGServlet() {
        System.out.println("PG Servlet Created");
    }

    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/plain");

        PrintWriter writer = resp.getWriter();

        // Step 1: Receive 10 PG text fields

        String pgName = req.getParameter("pgName");
        String ownerName = req.getParameter("ownerName");
        String location = req.getParameter("location");
        String address = req.getParameter("address");
        String contactNumber = req.getParameter("contactNumber");
        String email = req.getParameter("email");
        String rentPerMonth = req.getParameter("rentPerMonth");
        String sharingType = req.getParameter("sharingType");
        String foodAvailability = req.getParameter("foodAvailability");
        String totalRooms = req.getParameter("totalRooms");

        // Step 2: Print text fields in Tomcat

        System.out.println("========== PG DETAILS ==========");

        System.out.println("PG Name: " + pgName);
        System.out.println("Owner Name: " + ownerName);
        System.out.println("Location: " + location);
        System.out.println("Address: " + address);
        System.out.println("Contact Number: " + contactNumber);
        System.out.println("Email: " + email);
        System.out.println("Rent Per Month: " + rentPerMonth);
        System.out.println("Sharing Type: " + sharingType);
        System.out.println("Food Availability: " + foodAvailability);
        System.out.println("Total Rooms: " + totalRooms);

        // Step 3: Receive multiple files

        Collection<Part> parts = req.getParts();

        int fileCount = 0;

        // Step 4: Process uploaded files

        for (Part part : parts) {

            if ("pgImages".equals(part.getName())) {

                if (part.getSize() == 0) {
                    continue;
                }

                // Step 5: Validate file type

                String contentType = part.getContentType();

                if (!"image/jpeg".equalsIgnoreCase(contentType)
                        && !"image/png".equalsIgnoreCase(contentType)) {

                    System.out.println("Invalid file type uploaded");

                    writer.println("Only JPEG, JPG and PNG files are allowed");
                    return;
                }

                // Step 6: Generate unique filename

                String originalFileName = part.getSubmittedFileName();

                String fileName = System.currentTimeMillis()
                        + "_" + fileCount + "_"
                        + originalFileName;

                // Step 7: Save uploaded file

                part.write("D:/uploads/pg/" + fileName);

                fileCount++;

                System.out.println("File uploaded: " + fileName);
                System.out.println("File type: " + contentType);
                System.out.println("File size: " + part.getSize() + " bytes");
            }
        }

        // Step 8: Check uploaded files

        if (fileCount == 0) {

            writer.println("Please upload at least one PG image");

            System.out.println("No PG images uploaded");

            return;
        }

        // Step 9: Postman response

        writer.println("PG Registered Successfully!");

        writer.println("PG Name: " + pgName);
        writer.println("Owner Name: " + ownerName);
        writer.println("Location: " + location);
        writer.println("Address: " + address);
        writer.println("Contact Number: " + contactNumber);
        writer.println("Email: " + email);
        writer.println("Rent Per Month: " + rentPerMonth);
        writer.println("Sharing Type: " + sharingType);
        writer.println("Food Availability: " + foodAvailability);
        writer.println("Total Rooms: " + totalRooms);

        writer.println("Total Images Uploaded: " + fileCount);

        // Step 10: Tomcat success message

        System.out.println("Total Images Uploaded: " + fileCount);
        System.out.println("PG Registered Successfully!");
        System.out.println("================================");
    }
}
