package com.example.Uber.Service;

import com.example.Uber.Model.Ride;
import com.example.Uber.Model.User;
import com.example.Uber.Model.Driver;
import com.example.Uber.Repository.RideRepository;
import com.example.Uber.Repository.UserRepository;
import com.example.Uber.Repository.DriverRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class RideService {

    @Autowired
    private RideRepository rideRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private DriverRepository driverRepository;

    public List<Ride> getAllRides() {
        return rideRepository.findAll();
    }

    public Optional<Ride> getRideById(Long id) {
        return rideRepository.findById(id);
    }

    public List<Ride> getRidesByUser(Long userId) {
        return rideRepository.findByUser_UserId(userId);
    }

    public List<Ride> getRidesByDriver(Long driverId) {
        return rideRepository.findByDriver_DriverId(driverId);
    }

    public Ride requestRide(Ride ride) {
        User user = userRepository.findById(ride.getUser().getUserId()).orElseThrow(() -> new RuntimeException("User not found"));
        ride.setUser(user);
        ride.setRequestTime(LocalDateTime.now());
        ride.setStatus(Ride.RideStatus.REQUESTED);
        return rideRepository.save(ride);
    }

    public Ride acceptRide(Long rideId, Long driverId) {
        Ride ride = rideRepository.findById(rideId).orElseThrow(() -> new RuntimeException("Ride not found"));
        Driver driver = driverRepository.findById(driverId).orElseThrow(() -> new RuntimeException("Driver not found"));
        ride.setDriver(driver);
        ride.setStatus(Ride.RideStatus.ACCEPTED);
        ride.setStartTime(LocalDateTime.now());
        return rideRepository.save(ride);
    }

    public Ride completeRide(Long rideId) {
        Ride ride = rideRepository.findById(rideId).orElseThrow(() -> new RuntimeException("Ride not found"));
        ride.setStatus(Ride.RideStatus.COMPLETED);
        ride.setEndTime(LocalDateTime.now());
        // Calculate fare (simple logic, can be enhanced)
        ride.setFare(java.math.BigDecimal.valueOf(10.00)); // Example fare
        return rideRepository.save(ride);
    }

    public void deleteRide(Long id) {
        rideRepository.deleteById(id);
    }
}
