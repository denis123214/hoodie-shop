package com.example;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/hoodie/*")
public class UserServlet extends HttpServlet {


    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws IOException {

        String name = request.getParameter("name");

        // SESSION
        HttpSession session = request.getSession();
        session.setAttribute("username", name);

        // COOKIE
        Cookie cookie = new Cookie("user", name);
        cookie.setMaxAge(60 * 60);
        response.addCookie(cookie);

        response.setContentType("application/json; charset=UTF-8");

        PrintWriter out = response.getWriter();


        out.println("{");
        out.println("  \"status\": \"success\",");
        out.println("  \"message\": \"Замовлення створено\",");
        out.println("  \"user\": \"" + name + "\"");
        out.println("}");
    }
}