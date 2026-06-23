package org.car.controller;

import java.util.List;

import org.car.dao.Car;
import org.car.dao.User;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class RestApiController extends ParentController {

    @PostMapping("/register")
    public String register(
            @RequestParam String username,
            @RequestParam String password,
            @RequestParam String role) {

        boolean result =
                authService.register(
                        username,
                        password,
                        role);

        return result ?
                "Registration Successful" :
                "Username Already Exists";
    }

    @PostMapping("/login")
    public User login(
            @RequestParam String username,
            @RequestParam String password) {

        return loginService.getLogin(
                username,
                password);
    }

    @GetMapping("/cars")
    public List<Car> getCars() {

        return buyerService
                .viewAvailableCars();
    }

    @GetMapping("/cars/{id}")
    public Car getCar(
            @PathVariable int id) {

        return buyerService
                .viewCarDetails(id);
    }

    @PostMapping("/cars")
    public String addCar(
            @RequestBody Car car) {

        boolean result =
                carService.addCar(car);

        return result ?
                "Car Added" :
                "Failed";
    }

    @PutMapping("/cars/{id}")
    public String updateCar(
            @PathVariable int id,
            @RequestBody Car car) {

        car.setId(id);

        boolean result =
                carService.updateCar(car);

        return result ?
                "Car Updated" :
                "Failed";
    }

    @PostMapping("/cars/{id}/sold")
    public String sold(
            @PathVariable int id) {

        boolean result =
                carService.markAsSold(id,1);

        return result ?
                "Car Marked Sold" :
                "Failed";
    }

    @GetMapping("/cars/sold/{sellerId}")
    public List<Car> soldCars(
            @PathVariable int sellerId) {

        return sellerService
                .viewSoldCars(sellerId);
    }
}