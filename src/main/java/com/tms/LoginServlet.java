package com.tms;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/*
1. Реализуйте сервлет LoginServlet, который будет обрабатывать HTTP-запросы на вход пользователей(username и password передаются как параметры в пути).
Если такой пользователь найден в системе, сохраняйте роль(например, "USER" или "ADMIN") и имя пользователя в области видимости сессии.
2. Реализуйте сервлет HomeServlet, который будет выводить сообщение о том, кто вошёл в систему, и его роль.
Если пользователь не вошел в систему нужно сообщить что в доступе отказано(текст либо 401 статус код).
3. Настроить Listener чтобы он логировал всех пользователей которые вошли в систему.
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        record User(String userName, String password){} // рекорд User(Имя, Пароль)
        Map<User, String> users = new HashMap<>(); // мапа (User, роль)
        users.put(new User("Admin", "12345"), "admin");
        users.put(new User("Ivan", "123456"), "user");
        users.put(new User("Petr", "123456"), "guest");
        users.put(new User("Andrey", "1234567"), "user");
        resp.setContentType("text/html");
        HttpSession session = req.getSession();
        String userName = req.getParameter("user"); // получаем имя пользователя из пути
        String password = req.getParameter("password"); // получаем пароль из пути
        for (User user : users.keySet()) {
            if(user.userName().equals(userName) && user.password().equals(password)){
                session.setAttribute("userName", userName); // устанавливаем атрибут имя
                session.setAttribute("role", users.get(user)); // устанавливаем атрибут роль
                resp.getWriter().println("Вход в систему. Пользователь " + user.userName());
                break;
            }
        }
        if(session.getAttribute("userName")==null){
            resp.getWriter().println("Неверные логин или пароль");
        }

    }
}
