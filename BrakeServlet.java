
package com.xworkz.speed.servlet;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/brake", loadOnStartup = 3)
public class BrakeServlet extends GenericServlet {

    public BrakeServlet() {
        System.out.println("Created BrakeServlet");
    }

    @Override
    public void service(ServletRequest servletRequest,
                        ServletResponse servletResponse)
            throws ServletException, IOException {

        System.out.println("Brake service method");
    }
}
