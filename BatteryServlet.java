
package com.xworkz.speed.servlet;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import java.io.IOException;
import javax.servlet.annotation.WebServlet;

@WebServlet(urlPatterns = "/battery", loadOnStartup = 6)
public class BatteryServlet extends GenericServlet {

    public BatteryServlet() {
        System.out.println("Created BatteryServlet");
    }

    @Override
    public void service(ServletRequest servletRequest,
                        ServletResponse servletResponse)
            throws ServletException, IOException {

        System.out.println("Battery service method");
    }
}
