package org.car.controller;

import org.car.services.AuthService;
import org.car.services.BuyerService;
import org.car.services.CarService;
import org.car.services.HomeService;
import org.car.services.LoginService;
import org.car.services.PurchaseService;
import org.car.services.SellerService;
import org.springframework.beans.factory.annotation.Autowired;

public class ParentController {

    @Autowired
    protected HomeService homeService;

    @Autowired
    protected LoginService loginService;

    @Autowired
    protected AuthService authService;

    @Autowired
    protected CarService carService;

    @Autowired
    protected BuyerService buyerService;

    @Autowired
    protected SellerService sellerService;

    @Autowired
    protected PurchaseService purchaseService;

    public String title = "Used Car Marketplace";
}