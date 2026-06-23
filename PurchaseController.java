package org.car.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.car.dao.Purchase;
import org.car.dao.Role;
import org.car.dao.User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class PurchaseController extends ParentController {

    public PurchaseController() {
        System.out.println(getClass().getName() + " Object Created");
    }

    // POST /buyer/purchase — buyer purchases a car
    @RequestMapping(value = "/buyer/purchase", method = RequestMethod.POST)
    public ModelAndView purchaseCar(HttpServletRequest req, HttpServletResponse res) {
        Map m = new HashMap<>();
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("loginUser");

        if (user == null || !Role.BUYER.equalsIgnoreCase(user.getRole())) {
            m.put("errorMessage", "Access denied. Please login as a Buyer.");
            return new ModelAndView("login", m);
        }

        String carIdParam = req.getParameter("carId");
        if (carIdParam == null || carIdParam.trim().isEmpty()) {
            m.put("errorMessage", "Car ID is required.");
            m.put("loginUser", user.getUsername());
            return new ModelAndView("dashboard", m);
        }

        int carId = Integer.parseInt(carIdParam.trim());

        // Mark car as sold
        carService.markAsSold(carId, -1);

        // Record the purchase
        boolean purchased = purchaseService.addPurchase(user.getId(), carId);

        m.put("loginUser", user.getUsername());
        m.put("title", title);

        if (purchased) {
            m.put("successMessage", "Purchase successful!");
        } else {
            m.put("errorMessage", "Purchase failed. Car may already be sold.");
        }
        return new ModelAndView("dashboard", m);
    }

    // GET /buyer/purchases — buyer views their purchase history
    @RequestMapping(value = "/buyer/purchases", method = RequestMethod.GET)
    public ModelAndView viewPurchases(HttpServletRequest req, HttpServletResponse res) {
        Map m = new HashMap<>();
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("loginUser");

        if (user == null || !Role.BUYER.equalsIgnoreCase(user.getRole())) {
            m.put("errorMessage", "Access denied. Please login as a Buyer.");
            return new ModelAndView("login", m);
        }

        List<Purchase> purchaseList = purchaseService.getPurchasesByBuyer(user.getId());
        m.put("loginUser", user.getUsername());
        m.put("title", title);
        m.put("purchaseList", purchaseList);
        return new ModelAndView("dashboard", m);
    }
}