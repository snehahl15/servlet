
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

@WebServlet(urlPatterns = "/house")
@MultipartConfig(
        maxFileSize = 512000,
        maxRequestSize = 512000
)
public class HouseServlet extends HttpServlet {

    public HouseServlet(){
        System.out.println("house servlet");
    }

    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/plain");

        PrintWriter writer = resp.getWriter();

        // Step 1: Receive text fields

        String ownerName = req.getParameter("ownerName");

        System.out.println("OwnerName:"+ownerName);
        String houseName = req.getParameter("houseName");
        System.out.println("HouseName:"+houseName);
        String location = req.getParameter("location");
        System.out.println("Location:"+location);
        String rent = req.getParameter("rent");
        System.out.println("rent:"+rent);
        String numberOfRooms = req.getParameter("numberOfRooms");
        System.out.println("numberofrooms:"+numberOfRooms);

        // Step 2: Receive uploaded file

        Part image = req.getPart("houseImage");

        // Step 3: Validate file

        if (image == null || image.getSize() == 0) {
            writer.println("Please upload a house image");
            return;
        }

        // Step 4: Validate file size

        if (image.getSize() > 512000) {
            writer.println("File size must not exceed 500 KB");
            return;
        }

        // Step 5: Validate file type

        if (!"image/jpeg".equalsIgnoreCase(image.getContentType())) {
            writer.println("Only JPEG files are allowed");
            return;
        }

        // Step 6: Save uploaded file

        // image.write("D:/uploads/" + image.getSubmittedFileName());

        String fileName= System.currentTimeMillis()+"_"
                +image.getSubmittedFileName();
        image.write("D:/uploads/" +fileName);

        // Step 7: Send response

        writer.println("House Registered Successfully!");
        writer.println("Owner Name: " + ownerName);
        writer.println("House Name: " + houseName);
        writer.println("Location: " + location);
        writer.println("Rent: " + rent);
        writer.println("Number of Rooms: " + numberOfRooms);
        writer.println("Image Name: " + image.getSubmittedFileName());
    }
}
