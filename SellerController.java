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
public class SellerController extends ParentController {

    public SellerController() {
        System.out.println(getClass().getName() + " Object Created");
    }

    private User getAuthenticatedSeller(HttpServletRequest req) {
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("loginUser");
        if (user == null || !Role.SELLER.equalsIgnoreCase(user.getRole())) {
            return null;
        }
        return user;
    }

    @RequestMapping(value = "/seller/cars", method = RequestMethod.GET)
    public ModelAndView viewAllAvailableCars(HttpServletRequest req, HttpServletResponse res) {
        Map m = new HashMap<>();
        User user = getAuthenticatedSeller(req);

        if (user == null) {
            m.put("errorMessage", "Access denied. Please login as a Seller.");
            return new ModelAndView("login", m);
        }

        List<Car> carList = sellerService.viewAllAvailableCars();
        m.put("title", title);
        m.put("loginUser", user.getUsername());
        m.put("carList", carList);
        return new ModelAndView("dashboard", m);
    }

    @RequestMapping(value = "/seller/cars/sold", method = RequestMethod.GET)
    public ModelAndView viewSoldCars(HttpServletRequest req, HttpServletResponse res) {
        Map m = new HashMap<>();
        User user = getAuthenticatedSeller(req);

        if (user == null) {
            m.put("errorMessage", "Access denied. Please login as a Seller.");
            return new ModelAndView("login", m);
        }

        List<Car> soldCarList = sellerService.viewSoldCars(user.getId());
        m.put("title", title);
        m.put("loginUser", user.getUsername());
        m.put("carList", soldCarList);
        return new ModelAndView("dashboard", m);
    }

    @RequestMapping(value = "/seller/cars/add", method = RequestMethod.POST)
    public ModelAndView addCar(HttpServletRequest req, HttpServletResponse res) {
        Map m = new HashMap<>();
        User user = getAuthenticatedSeller(req);

        if (user == null) {
            m.put("errorMessage", "Access denied. Please login as a Seller.");
            return new ModelAndView("login", m);
        }

        String brand        = req.getParameter("brand");
        String model        = req.getParameter("model");
        String yearParam    = req.getParameter("year");
        String color        = req.getParameter("color");
        String priceParam   = req.getParameter("price");
        String description  = req.getParameter("description");
        String ownerHistory = req.getParameter("ownershipHistory");

        if (brand == null || brand.trim().isEmpty() ||
            model == null || model.trim().isEmpty() ||
            yearParam == null || yearParam.trim().isEmpty() ||
            color == null || color.trim().isEmpty() ||
            priceParam == null || priceParam.trim().isEmpty()) {
            m.put("errorMessage", "Brand, Model, Year, Color and Price are required.");
            m.put("loginUser", user.getUsername());
            return new ModelAndView("dashboard", m);
        }

        Car car = new Car();
        car.setBrand(brand.trim());
        car.setModel(model.trim());
        car.setYear(Integer.parseInt(yearParam.trim()));
        car.setColor(color.trim());
        car.setPrice(Double.parseDouble(priceParam.trim()));
        car.setDescription(description != null ? description.trim() : "");
        car.setOwnershipHistory(ownerHistory != null ? ownerHistory.trim() : "");
        car.setSellerId(user.getId());

        boolean success = carService.addCar(car);

        m.put("loginUser", user.getUsername());
        m.put("title", title);
        if (success) {
            m.put("successMessage", "Car added successfully.");
        } else {
            m.put("errorMessage", "Failed to add car. Please try again.");
        }
        return new ModelAndView("dashboard", m);
    }

    @RequestMapping(value = "/seller/cars/update", method = RequestMethod.POST)
    public ModelAndView updateCar(HttpServletRequest req, HttpServletResponse res) {
        Map m = new HashMap<>();
        User user = getAuthenticatedSeller(req);

        if (user == null) {
            m.put("errorMessage", "Access denied. Please login as a Seller.");
            return new ModelAndView("login", m);
        }

        String carIdParam   = req.getParameter("carId");
        String brand        = req.getParameter("brand");
        String model        = req.getParameter("model");
        String yearParam    = req.getParameter("year");
        String color        = req.getParameter("color");
        String priceParam   = req.getParameter("price");
        String description  = req.getParameter("description");
        String ownerHistory = req.getParameter("ownershipHistory");

        if (carIdParam == null || carIdParam.trim().isEmpty()) {
            m.put("errorMessage", "Car ID is required.");
            m.put("loginUser", user.getUsername());
            return new ModelAndView("dashboard", m);
        }

        int carId = Integer.parseInt(carIdParam.trim());
        Car existing = carService.getCarById(carId);

        if (existing == null) {
            m.put("errorMessage", "Car not found.");
            m.put("loginUser", user.getUsername());
            return new ModelAndView("dashboard", m);
        }

        if (existing.getSellerId() != user.getId()) {
            m.put("errorMessage", "You can only update your own listings.");
            m.put("loginUser", user.getUsername());
            return new ModelAndView("dashboard", m);
        }

        if (brand != null && !brand.trim().isEmpty())         existing.setBrand(brand.trim());
        if (model != null && !model.trim().isEmpty())         existing.setModel(model.trim());
        if (yearParam != null && !yearParam.trim().isEmpty()) existing.setYear(Integer.parseInt(yearParam.trim()));
        if (color != null && !color.trim().isEmpty())         existing.setColor(color.trim());
        if (priceParam != null && !priceParam.trim().isEmpty()) existing.setPrice(Double.parseDouble(priceParam.trim()));
        if (description != null)                              existing.setDescription(description.trim());
        if (ownerHistory != null)                             existing.setOwnershipHistory(ownerHistory.trim());

        boolean success = carService.updateCar(existing);

        m.put("loginUser", user.getUsername());
        m.put("title", title);
        if (success) {
            m.put("successMessage", "Car updated successfully.");
        } else {
            m.put("errorMessage", "Failed to update car.");
        }
        return new ModelAndView("dashboard", m);
    }

    @RequestMapping(value = "/seller/cars/markSold", method = RequestMethod.POST)
    public ModelAndView markAsSold(HttpServletRequest req, HttpServletResponse res) {
        Map m = new HashMap<>();
        User user = getAuthenticatedSeller(req);

        if (user == null) {
            m.put("errorMessage", "Access denied. Please login as a Seller.");
            return new ModelAndView("login", m);
        }

        String carIdParam = req.getParameter("carId");
        if (carIdParam == null || carIdParam.trim().isEmpty()) {
            m.put("errorMessage", "Car ID is required.");
            m.put("loginUser", user.getUsername());
            return new ModelAndView("dashboard", m);
        }

        int carId = Integer.parseInt(carIdParam.trim());
        boolean success = carService.markAsSold(carId, user.getId());

        m.put("loginUser", user.getUsername());
        m.put("title", title);
        if (success) {
            m.put("successMessage", "Car marked as sold.");
        } else {
            m.put("errorMessage", "Failed to mark car as sold.");
        }
        return new ModelAndView("dashboard", m);
    }
}