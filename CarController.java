package org.car.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.car.dao.Car;
import org.car.dao.User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class CarController extends ParentController {

    public CarController() {
        System.out.println(getClass().getName() + " Object Created");
    }

    // GET /cars — all available cars (accessible by both BUYER and SELLER)
    @RequestMapping(value = "/cars", method = RequestMethod.GET)
    public ModelAndView getAllAvailableCars(HttpServletRequest req, HttpServletResponse res) {
        Map m = new HashMap<>();
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("loginUser");

        if (user == null) {
            m.put("errorMessage", "Please login to continue.");
            return new ModelAndView("login", m);
        }

        List<Car> carList = carService.getAllAvailableCars();
        m.put("title", title);
        m.put("loginUser", user.getUsername());
        m.put("carList", carList);
        return new ModelAndView("dashboard", m);
    }

    // GET /cars/details?carId=1 — view one car's details
    @RequestMapping(value = "/cars/details", method = RequestMethod.GET)
    public ModelAndView getCarDetails(HttpServletRequest req, HttpServletResponse res) {
        Map m = new HashMap<>();
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("loginUser");

        if (user == null) {
            m.put("errorMessage", "Please login to continue.");
            return new ModelAndView("login", m);
        }

        String carIdParam = req.getParameter("carId");
        if (carIdParam == null || carIdParam.trim().isEmpty()) {
            m.put("errorMessage", "Car ID is required.");
            m.put("loginUser", user.getUsername());
            return new ModelAndView("dashboard", m);
        }

        int carId = Integer.parseInt(carIdParam.trim());
        Car car = carService.getCarById(carId);

        if (car == null) {
            m.put("errorMessage", "Car not found.");
            m.put("loginUser", user.getUsername());
            return new ModelAndView("dashboard", m);
        }

        m.put("title", title);
        m.put("loginUser", user.getUsername());
        m.put("car", car);
        return new ModelAndView("dashboard", m);
    }
}