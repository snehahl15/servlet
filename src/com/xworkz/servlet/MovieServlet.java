package com.xworkz.servlet;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/movie",loadOnStartup = 1)
public class MovieServlet extends GenericServlet {


    public  MovieServlet(){
        System.out.println("Created Movie Servlet");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

         String movieName =  servletRequest.getParameter("movieName");
      String language =   servletRequest.getParameter("language");
       String genre =   servletRequest.getParameter("genre");
       Integer duration =  Integer.parseInt(servletRequest.getParameter("duration"));
        if (duration <= 4) {
            System.out.println("Valid Movie Duration");
        } else {
            System.out.println("Invalid Movie Duration");
        }
      Integer releaseYear =   Integer.parseInt(servletRequest.getParameter("releaseYear"));
       Double rating =    Double.parseDouble(servletRequest.getParameter("rating"));
     Double ticketPrice =   Double.parseDouble( servletRequest.getParameter("ticketPrice"));

        System.out.println("Movie Name:"+movieName);
        System.out.println("language :"+language);
        System.out.println("genre:" +genre);
        System.out.println("duration:"+duration);
        System.out.println("release Year:"+releaseYear);
        System.out.println("rating:"+rating);
        System.out.println("ticketPrice:"+ticketPrice);

        servletResponse.getWriter().println("Movie Data processed successfully ");



    }
}
