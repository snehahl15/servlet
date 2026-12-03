
package com.xworkz.speed.servlet;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/customer", loadOnStartup = 8)
public class CustomerServlet extends GenericServlet {

    public CustomerServlet() {
        System.out.println("Created CustomerServlet");
    }

    @Override
    public void service(ServletRequest servletRequest,
                        ServletResponse servletResponse)
            throws ServletException, IOException {

        System.out.println("Customer service method");
    }
}
