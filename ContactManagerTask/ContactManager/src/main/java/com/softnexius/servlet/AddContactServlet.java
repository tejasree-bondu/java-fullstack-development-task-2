package com.softnexius.servlet;

import com.softnexius.model.Contact;
import com.softnexius.util.ValidationUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/contacts/add")
public class AddContactServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("/contact-form.jsp")
                .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");

        boolean valid = true;

        if (!ValidationUtil.isValidName(name)) {
            request.setAttribute("nameError", "Please enter valid name");
            valid = false;
        }

        if (!ValidationUtil.isValidEmail(email)) {
            request.setAttribute("emailError", "Invalid email address");
            valid = false;
        }

        if (!ValidationUtil.isValidPhone(phone)) {
            request.setAttribute("phoneError", "Use 10-digit format");
            valid = false;
        }

        request.setAttribute("name", name);
        request.setAttribute("email", email);
        request.setAttribute("phone", phone);

        if (!valid) {
            request.getRequestDispatcher("/contact-form.jsp")
                    .forward(request, response);
            return;
        }

        HttpSession session = request.getSession();

        List<Contact> contacts =
                (List<Contact>) session.getAttribute("contacts");

        if (contacts == null) {
            contacts = new ArrayList<>();
        }

        Contact contact = new Contact(
                contacts.size() + 1,
                name,
                email,
                phone
        );

        contacts.add(contact);

        session.setAttribute("contacts", contacts);

        response.sendRedirect(request.getContextPath() + "/contacts");
    }
}