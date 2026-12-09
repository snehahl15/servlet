
package com.xworkz.speed.servlet;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/mechanic", loadOnStartup = 9)
public class MechanicServlet extends GenericServlet {

    public MechanicServlet() {
        System.out.println("Created MechanicServlet");
    }

    @Override
    public void service(ServletRequest servletRequest,
                        ServletResponse servletResponse)
            throws ServletException, IOException {

        System.out.println("Mechanic service method");
    }
}
