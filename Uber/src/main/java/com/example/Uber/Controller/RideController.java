package com.example.Uber.Controller;

import com.example.Uber.Model.Ride;
import com.example.Uber.Service.RideService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rides")
public class RideController {

    @Autowired
    private RideService rideService;

    @GetMapping
    public List<Ride> getAllRides() {
        return rideService.getAllRides();
    }

    @GetMapping("/{id}")
    public Ride getRideById(@PathVariable Long id) {
        return rideService.getRideById(id).orElseThrow(() -> new RuntimeException("Ride not found"));
    }

    @GetMapping("/user/{id}")
    public List<Ride> getRidesByUser(@PathVariable Long id) {
        return rideService.getRidesByUser(id);
    }

    @GetMapping("/driver/{id}")
    public List<Ride> getRidesByDriver(@PathVariable Long id) {
        return rideService.getRidesByDriver(id);
    }

    @PostMapping
    public Ride requestRide(@RequestBody Ride ride) {
        return rideService.requestRide(ride);
    }

    @PutMapping("/{id}/accept")
    public Ride acceptRide(@PathVariable Long id, @RequestParam Long driverId) {
        return rideService.acceptRide(id, driverId);
    }

    @PutMapping("/{id}/complete")
    public Ride completeRide(@PathVariable Long id) {
        return rideService.completeRide(id);
    }

    @DeleteMapping("/{id}")
    public void deleteRide(@PathVariable Long id) {
        rideService.deleteRide(id);
    }
}
