package com.VehicleRental.Backend.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class RentalInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long rentalId;
    private double totalCost;
    private LocalDateTime pickUp;
    private  LocalDateTime dropOff;
    private int rentalPeriod;
    @ManyToOne
    @JoinColumn(name = "employeeId", nullable = true)
    private Employee employee;
    @ManyToOne
    @JoinColumn(name = "vehicleId", nullable = false)
    private Vehicle vehicle;
    @ManyToOne
    @JoinColumn(name = "customerId", nullable = false)
    private Customer customer;

    @OneToOne(mappedBy = "rentalInfo", cascade = CascadeType.ALL)
    private Payment payment;

    @Enumerated(EnumType.STRING)
    private RentalStatus status;

    public boolean isActive() {
        LocalDateTime now = LocalDateTime.now();
        return now.isAfter(pickUp) && now.isBefore(dropOff) && status == RentalStatus.ACTIVE;
    }

    public boolean isAvailableForCancellation() {
        return status == RentalStatus.NEW ||
                (status == RentalStatus.CONFIRMED && LocalDateTime.now().isBefore(pickUp.minusHours(24)));
    }

}

