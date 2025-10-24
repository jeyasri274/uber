package com.example.Uber.Service;

import com.example.Uber.Model.Driver;
import com.example.Uber.Repository.DriverRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class DriverService {

    @Autowired
    private DriverRepository driverRepository;

    public List<Driver> getAllDrivers() {
        return driverRepository.findAll();
    }

    public Optional<Driver> getDriverById(Long id) {
        return driverRepository.findById(id);
    }

    public Driver createDriver(Driver driver) {
        if (driverRepository.existsByEmail(driver.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
        driver.setJoinDate(LocalDateTime.now());
        return driverRepository.save(driver);
    }

    public Driver updateDriver(Long id, Driver driverDetails) {
        Driver driver = driverRepository.findById(id).orElseThrow(() -> new RuntimeException("Driver not found"));
        driver.setName(driverDetails.getName());
        driver.setEmail(driverDetails.getEmail());
        driver.setContactNo(driverDetails.getContactNo());
        driver.setVehicleNo(driverDetails.getVehicleNo());
        driver.setRatingAvg(driverDetails.getRatingAvg());
        return driverRepository.save(driver);
    }

    public void deleteDriver(Long id) {
        driverRepository.deleteById(id);
    }
}
