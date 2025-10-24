package com.example.Uber.Service;

import com.example.Uber.Model.Payment;
import com.example.Uber.Model.Ride;
import com.example.Uber.Repository.PaymentRepository;
import com.example.Uber.Repository.RideRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private RideRepository rideRepository;

    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    public Optional<Payment> getPaymentById(Long id) {
        return paymentRepository.findById(id);
    }

    public Payment getPaymentByRideId(Long rideId) {
        return paymentRepository.findByRide_RideId(rideId);
    }

    public Payment createPayment(Payment payment) {
        Ride ride = rideRepository.findById(payment.getRide().getRideId()).orElseThrow(() -> new RuntimeException("Ride not found"));
        payment.setRide(ride);
        payment.setPaymentDate(LocalDateTime.now());
        return paymentRepository.save(payment);
    }

    public Payment updatePayment(Long id, Payment paymentDetails) {
        Payment payment = paymentRepository.findById(id).orElseThrow(() -> new RuntimeException("Payment not found"));
        payment.setAmount(paymentDetails.getAmount());
        payment.setPaymentMethod(paymentDetails.getPaymentMethod());
        payment.setStatus(paymentDetails.getStatus());
        return paymentRepository.save(payment);
    }

    public void deletePayment(Long id) {
        paymentRepository.deleteById(id);
    }
}
