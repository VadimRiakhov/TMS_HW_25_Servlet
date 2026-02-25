package com.tms;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/*
2. Реализуйте сервлет HomeServlet, который будет выводить сообщение о том, кто вошёл в систему, и его роль.
Если пользователь не вошел в систему нужно сообщить что в доступе отказано(текст либо 401 статус код).
 */

@WebServlet("/home")
public class HomeServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        HttpSession session = req.getSession();
        if(session!=null && session.getAttribute("userName")!=null){
            String user = (String)session.getAttribute("userName");
            String role = (String)session.getAttribute("role");
            resp.getWriter().printf("Пользователь - %s. Роль - %s", user, role);
        }
        else{
            resp.getWriter().printf("В доступе отказано");
        }
    }
}
