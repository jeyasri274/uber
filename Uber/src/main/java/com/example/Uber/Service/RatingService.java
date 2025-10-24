package com.example.Uber.Service;

import com.example.Uber.Model.Rating;
import com.example.Uber.Model.Ride;
import com.example.Uber.Model.User;
import com.example.Uber.Model.Driver;
import com.example.Uber.Repository.RatingRepository;
import com.example.Uber.Repository.RideRepository;
import com.example.Uber.Repository.UserRepository;
import com.example.Uber.Repository.DriverRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class RatingService {

    @Autowired
    private RatingRepository ratingRepository;

    @Autowired
    private RideRepository rideRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private DriverRepository driverRepository;

    public List<Rating> getAllRatings() {
        return ratingRepository.findAll();
    }

    public Optional<Rating> getRatingById(Long id) {
        return ratingRepository.findById(id);
    }

    public List<Rating> getRatingsByDriver(Long driverId) {
        return ratingRepository.findByDriver_DriverId(driverId);
    }

    public Rating createRating(Rating rating) {
        Ride ride = rideRepository.findById(rating.getRide().getRideId()).orElseThrow(() -> new RuntimeException("Ride not found"));
        User user = userRepository.findById(rating.getUser().getUserId()).orElseThrow(() -> new RuntimeException("User not found"));
        Driver driver = driverRepository.findById(rating.getDriver().getDriverId()).orElseThrow(() -> new RuntimeException("Driver not found"));
        rating.setRide(ride);
        rating.setUser(user);
        rating.setDriver(driver);
        rating.setRatingDate(LocalDateTime.now());
        return ratingRepository.save(rating);
    }

    public Rating updateRating(Long id, Rating ratingDetails) {
        Rating rating = ratingRepository.findById(id).orElseThrow(() -> new RuntimeException("Rating not found"));
        rating.setRating(ratingDetails.getRating());
        rating.setReview(ratingDetails.getReview());
        return ratingRepository.save(rating);
    }

    public void deleteRating(Long id) {
        ratingRepository.deleteById(id);
    }
}
