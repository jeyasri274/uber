package com.example.Uber.Repository;

import com.example.Uber.Model.Ride;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RideRepository extends JpaRepository<Ride, Long> {
    List<Ride> findByUser_UserId(Long userId);
    List<Ride> findByDriver_DriverId(Long driverId);
}
