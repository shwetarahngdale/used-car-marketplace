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
public class HomeController extends ParentController {

    public HomeController() {
        System.out.println(getClass().getName() + " Object Created");
    }

    @RequestMapping(value = "/home", method = RequestMethod.GET)
    public ModelAndView home(HttpServletRequest req) {
        Map m = new HashMap<>();
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("loginUser");
        if (user != null) {
            m.put("loginUser", user.getUsername());
        }
        m.put("title", title);
        return new ModelAndView("index", m);
    }

    @RequestMapping(value = "/", method = RequestMethod.GET)
    public ModelAndView index(HttpServletRequest req, HttpServletResponse res) {
        Map m = new HashMap<>();
        HttpSession httpSession = req.getSession();
        User user = (User) httpSession.getAttribute("loginUser");
        if (user == null) {
            return new ModelAndView("login", m);
        } else {
            m.put("loginUser", user.getUsername());
            m.put("title", title);
            return new ModelAndView("index", m);
        }
    }

    @RequestMapping(value = "/back", method = RequestMethod.GET)
    public ModelAndView back(HttpServletRequest req, HttpServletResponse res) {
        Map m = new HashMap<>();
        HttpSession httpSession = req.getSession();
        User user = (User) httpSession.getAttribute("loginUser");
        if (user == null) {
            return new ModelAndView("login", m);
        } else {
            m.put("loginUser", user.getUsername());
            m.put("title", title);
            return new ModelAndView("index", m);
        }
    }
}