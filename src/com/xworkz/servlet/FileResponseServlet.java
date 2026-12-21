
package com.xworkz.servlet;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;

@WebServlet("/download")
public class FileResponseServlet extends HttpServlet {

    public FileResponseServlet(){
        System.out.println("File Response");
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response) throws IOException {

        File file = new File("D:\\sample.pdf");

        if (!file.exists()) {
            response.sendError(404, "PDF file not found");
            return;
        }

        response.setContentType("application/pdf");

        response.setHeader("Content-Disposition",
                "attachment; filename=\"" + file.getName() + "\"");

        response.setContentLengthLong(file.length());

        try (FileInputStream input = new FileInputStream(file);
             OutputStream output = response.getOutputStream()) {

            byte[] buffer = new byte[4096];
            int bytesRead;

            while ((bytesRead = input.read(buffer)) != -1) {
                output.write(buffer, 0, bytesRead);
            }

            output.flush();
        }
    }
}
