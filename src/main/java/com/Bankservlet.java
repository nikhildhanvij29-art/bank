package com.bank;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/account")
public class BankServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        response.getWriter().println(
            "<html><body>" +
            "<h1>Welcome to BANK Application</h1>" +
            "<h2>Account Dashboard</h2>" +
            "<p>Account Holder: Demo Customer</p>" +
            "<p>Account Number: XXXX1234</p>" +
            "<p>Available Balance: Rs. 25000</p>" +
            "<p>This is sample banking data.</p>" +
            "</body></html>"
        );
    }
}

