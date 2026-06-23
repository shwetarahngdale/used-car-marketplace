package org.car.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.car.dao.Car;
import org.car.dao.Role;
import org.car.dao.User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class BuyerController extends ParentController {

    public BuyerController() {
        System.out.println(getClass().getName() + " Object Created");
    }

    private User getAuthenticatedBuyer(HttpServletRequest req) {
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("loginUser");
        if (user == null || !Role.BUYER.equalsIgnoreCase(user.getRole())) {
            return null;
        }
        return user;
    }

    @RequestMapping(value = "/buyer/cars", method = RequestMethod.GET)
    public ModelAndView viewAvailableCars(HttpServletRequest req, HttpServletResponse res) {
        Map m = new HashMap<>();
        User user = getAuthenticatedBuyer(req);

        if (user == null) {
            m.put("errorMessage", "Access denied. Please login as a Buyer.");
            return new ModelAndView("login", m);
        }

        List<Car> carList = buyerService.viewAvailableCars();
        m.put("title", title);
        m.put("loginUser", user.getUsername());
        m.put("carList", carList);
        return new ModelAndView("dashboard", m);
    }

    @RequestMapping(value = "/buyer/cars/details", method = RequestMethod.GET)
    public ModelAndView viewCarDetails(HttpServletRequest req, HttpServletResponse res) {
        Map m = new HashMap<>();
        User user = getAuthenticatedBuyer(req);

        if (user == null) {
            m.put("errorMessage", "Access denied. Please login as a Buyer.");
            return new ModelAndView("login", m);
        }

        String carIdParam = req.getParameter("carId");
        if (carIdParam == null || carIdParam.trim().isEmpty()) {
            m.put("errorMessage", "Car ID is required.");
            return new ModelAndView("dashboard", m);
        }

        int carId = Integer.parseInt(carIdParam.trim());
        Car car = buyerService.viewCarDetails(carId);

        if (car == null) {
            m.put("errorMessage", "Car not found or not available.");
            return new ModelAndView("dashboard", m);
        }

        m.put("title", title);
        m.put("loginUser", user.getUsername());
        m.put("car", car);
        return new ModelAndView("dashboard", m);
    }
}