package com.example.Uber.Controller;

import com.example.Uber.Model.User;
import com.example.Uber.Model.Driver;
import com.example.Uber.Model.Ride;
import com.example.Uber.Service.UserService;
import com.example.Uber.Service.DriverService;
import com.example.Uber.Service.RideService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class WebController {

    @Autowired
    private UserService userService;

    @Autowired
    private DriverService driverService;

    @Autowired
    private RideService rideService;

    @GetMapping("/")
    public String index(Model model) {
        return "index";
    }

    @GetMapping("/users")
    public String users(Model model) {
        model.addAttribute("users", userService.getAllUsers());
        return "users";
    }

    @PostMapping("/users")
    public String createUser(String name, String email, String contactNo) {
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setContactNo(contactNo);
        userService.createUser(user);
        return "redirect:/users";
    }

    @GetMapping("/drivers")
    public String drivers(Model model) {
        model.addAttribute("drivers", driverService.getAllDrivers());
        return "drivers";
    }

    @PostMapping("/drivers")
    public String createDriver(String name, String email, String contactNo, String vehicleNo, float ratingAvg) {
        Driver driver = new Driver();
        driver.setName(name);
        driver.setEmail(email);
        driver.setContactNo(contactNo);
        driver.setVehicleNo(vehicleNo);
        driver.setRatingAvg(ratingAvg);
        driverService.createDriver(driver);
        return "redirect:/drivers";
    }

    @GetMapping("/request-ride")
    public String requestRide(Model model) {
        return "request-ride";
    }

    @PostMapping("/rides")
    public String requestRide(long userId, String pickupLocation, String dropLocation) {
        Ride ride = new Ride();
        ride.setUser(userService.getUserById(userId).orElseThrow(() -> new RuntimeException("User not found")));
        ride.setPickupLocation(pickupLocation);
        ride.setDropLocation(dropLocation);
        rideService.requestRide(ride);
        return "redirect:/rides";
    }

    @GetMapping("/rides")
    public String rides(Model model) {
        model.addAttribute("rides", rideService.getAllRides());
        return "rides";
    }
}
