package com.xworkz.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
import java.io.*;
import java.nio.charset.StandardCharsets;

@WebServlet (urlPatterns = "/file")
@MultipartConfig

public class FileUploadReadServlet extends HttpServlet {


    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {


        PrintWriter printWriter = resp.getWriter();

        Part part = req.getPart("uploadFile");
        // System.out.println("uploadfile:"+part);
        if (part == null || part.getSize() == 0) {
            printWriter.println("file not uploaded");


        }

        try (InputStream inputStream = part.getInputStream();
             BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {

            String line;
            while ((line = reader.readLine()) != null) {

                System.out.println(line);
                printWriter.println(line);
            }


        }
    }
}
