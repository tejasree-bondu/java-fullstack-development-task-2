package com.softnexius.servlet;

import com.softnexius.model.Contact;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/contacts")
public class ContactServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        List<Contact> contacts =
                (List<Contact>) session.getAttribute("contacts");

        if (contacts == null) {
            contacts = new ArrayList<>();
            session.setAttribute("contacts", contacts);
        }

        String servletPath = request.getServletPath();

        if ("/contacts/add".equals(servletPath)) {

            request.getRequestDispatcher("/contact-form.jsp")
                    .forward(request, response);

        } else {

            request.setAttribute("contacts", contacts);

            request.getRequestDispatcher("/contact-list.jsp")
                    .forward(request, response);
        }
    }
}