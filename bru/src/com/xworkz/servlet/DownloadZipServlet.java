
package com.xworkz.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

@WebServlet(urlPatterns = "/downloadZip")
public class DownloadZipServlet extends HttpServlet {

    public DownloadZipServlet() {
        System.out.println("DownloadZipServlet Created");
    }

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        File folder = new File("D:/uploads/pg/");

        if (!folder.exists() || !folder.isDirectory()) {
            resp.setContentType("text/plain");
            resp.getWriter().println("Folder not found");
            System.out.println("Folder not found");
            return;
        }

        File[] files = folder.listFiles();

        if (files == null || files.length == 0) {
            resp.setContentType("text/plain");
            resp.getWriter().println("No files found");
            System.out.println("No files found");
            return;
        }

        resp.setContentType("application/zip");

        resp.setHeader("Content-Disposition",
                "attachment; filename=\"pgImages.zip\"");

        int fileCount = 0;

        try (ZipOutputStream zipOutputStream =
                     new ZipOutputStream(resp.getOutputStream())) {

            byte[] buffer = new byte[1024];

            for (File file : files) {

                if (file.isFile()) {

                    try (FileInputStream inputStream =
                                 new FileInputStream(file)) {

                        ZipEntry zipEntry =
                                new ZipEntry(file.getName());

                        zipOutputStream.putNextEntry(zipEntry);

                        int bytesRead;

                        while ((bytesRead = inputStream.read(buffer)) != -1) {
                            zipOutputStream.write(buffer, 0, bytesRead);
                        }

                        zipOutputStream.closeEntry();

                        fileCount++;

                        System.out.println("Added to ZIP: " + file.getName());
                    }
                }
            }

            zipOutputStream.finish();

            System.out.println("Total files added: " + fileCount);
            System.out.println("ZIP created successfully!");

        }
    }
}
