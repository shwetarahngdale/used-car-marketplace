package org.car.controller;

import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class AuthController extends ParentController {

    public AuthController() {
        System.out.println(getClass().getName() + " Object Created");
    }

    // GET /register — show registration form
    @RequestMapping(value = "/register", method = RequestMethod.GET)
    public ModelAndView showRegister(HttpServletRequest req, HttpServletResponse res) {
        Map m = new HashMap<>();
        m.put("title", title);
        return new ModelAndView("login", m);  // reuse login.jsp or add a register.jsp
    }

    // POST /register — process registration
    @RequestMapping(value = "/register", method = RequestMethod.POST)
    public ModelAndView register(HttpServletRequest req, HttpServletResponse res) {
        Map m = new HashMap<>();
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String role     = req.getParameter("role");   // "BUYER" or "SELLER"

        if (username == null || username.trim().isEmpty() ||
            password == null || password.trim().isEmpty() ||
            role == null     || role.trim().isEmpty()) {
            m.put("errorMessage", "All fields are required.");
            return new ModelAndView("login", m);
        }

        boolean success = authService.register(username.trim(), password.trim(), role.trim());

        if (success) {
            m.put("successMessage", "Registration successful! Please login.");
            return new ModelAndView("login", m);
        } else {
            m.put("errorMessage", "Username already taken. Please choose another.");
            return new ModelAndView("login", m);
        }
    }
}