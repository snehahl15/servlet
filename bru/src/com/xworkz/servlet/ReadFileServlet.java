
package com.xworkz.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.ServletOutputStream;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

@WebServlet(urlPatterns = "/readFile")
public class ReadFileServlet extends HttpServlet {

    public ReadFileServlet() {
        System.out.println("ReadFileServlet Created");
    }

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        // Step 1: Locate the file

        File file = new File("D:/uploads/pg/1797435584515_0_pg3.png");

        // Step 2: Check whether file exists

        if (!file.exists()) {

            resp.setContentType("text/plain");

            resp.getWriter().println("File not found");

            System.out.println("File not found");

            return;
        }

        // Step 3: Set response content type

        resp.setContentType("image/jpeg");

        // Step 4: Set file download name

        resp.setHeader("Content-Disposition",
                "attachment; filename=\"1797435584515_0_pg3.png\"");

        // Step 5: Read and send file

        try (FileInputStream inputStream = new FileInputStream(file);
             ServletOutputStream outputStream = resp.getOutputStream()) {

            byte[] buffer = new byte[1024];

            int bytesRead;

            while ((bytesRead = inputStream.read(buffer)) != -1) {

                outputStream.write(buffer, 0, bytesRead);
            }

            outputStream.flush();

            System.out.println("File sent successfully: " + file.getName());
        }
    }
}
