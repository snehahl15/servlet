
package com.xworkz.speed.servlet;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/payment", loadOnStartup = 10)
public class PaymentServlet extends GenericServlet {

    public PaymentServlet() {
        System.out.println("Created PaymentServlet");
    }

    @Override
    public void service(ServletRequest servletRequest,
                        ServletResponse servletResponse)
            throws ServletException, IOException {

        System.out.println("Payment service method");
    }
}
