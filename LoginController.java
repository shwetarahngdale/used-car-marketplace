package org.car.controller;

import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.car.dao.User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class LoginController extends ParentController {

    public LoginController() {
        System.out.println(getClass().getName() + " Object Created");
    }

    // GET /login — show login page
    @RequestMapping(value = "/login", method = RequestMethod.GET)
    public ModelAndView showLogin(HttpServletRequest req, HttpServletResponse res) {
        Map m = new HashMap<>();
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("loginUser");
        if (user != null) {
            m.put("loginUser", user.getUsername());
            m.put("title", title);
            return new ModelAndView("index", m);
        }
        return new ModelAndView("login", m);
    }

    // POST /login — process login form
    @RequestMapping(value = "/login", method = RequestMethod.POST)
    public ModelAndView login(HttpServletRequest req, HttpServletResponse res) {
        Map m = new HashMap<>();
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        User userResult = loginService.getLogin(username, password);
        HttpSession httpSession = req.getSession();

        if (userResult != null) {
            m.put("title", title);
            m.put("loginUser", userResult.getUsername());
            httpSession.setAttribute("loginUser", userResult);
            return new ModelAndView("index", m);
        } else {
            m.put("errorMessage", "Invalid username or password! Please try again");
            return new ModelAndView("login", m);
        }
    }

    // GET /logout
    @RequestMapping(value = "/logout", method = RequestMethod.GET)
    public ModelAndView logout(HttpServletRequest req, HttpServletResponse res) {
        Map m = new HashMap<>();
        HttpSession httpSession = req.getSession();
        httpSession.invalidate();
        return new ModelAndView("login", m);
    }
}