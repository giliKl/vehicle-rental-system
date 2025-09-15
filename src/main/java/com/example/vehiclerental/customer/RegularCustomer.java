package com.example.vehiclerental.customer;

import com.example.vehiclerental.vehicle.Vehicle;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a regular customer who rents vehicles at the standard rate.
 */
public class RegularCustomer implements Customer{
    private String name;
    private List<Vehicle> rentedVehicles = new ArrayList<>();

    public RegularCustomer(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return this.name;
    }

    /**
     * Rents a vehicle for the specified number of days at the standard rate.
     * The total cost is printed to the console.
     *
     * @param vehicle the vehicle being rented
     * @param days    number of rental days
     */
    @Override
    public void rentVehicle(Vehicle vehicle, int days) {
        rentedVehicles.add(vehicle);
        double cost =vehicle.calculateRentalCost(days);
        System.out.println(name+" rented "+vehicle.toString()+" for "+days+" . Total cost:"+cost);
    }

    @Override
    public List<Vehicle> getRentedVehicles() {
        return rentedVehicles;
    }
}
