package com.example.vehiclerental.customer;

import com.example.vehiclerental.vehicle.Vehicle;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a corporate customer who rents vehicles on behalf of a company.
 * Corporate customers receive a discount on rental costs.
 */

public class CorporateCustomer implements  Customer{
    private String name;
    private String companyName;
    private List<Vehicle> rentedVehicles = new ArrayList<>();
    private static final double DISCOUNT_RATE = 0.9; // 10% discount

    public CorporateCustomer(String name, String companyName) {
        this.name = name;
        this.companyName = companyName;
    }

    @Override
    public String getName() {
        return name + " (" + companyName + ")";
    }

    /**
     * Rents a vehicle for the specified number of days at a discounted rate.
     * The total discounted cost is printed to the console.
     *
     * @param vehicle the vehicle being rented
     * @param days    number of rental days
     */
    @Override
    public void rentVehicle(Vehicle vehicle, int days) {
        rentedVehicles.add(vehicle);
        double cost = vehicle.calculateRentalCost(days) * DISCOUNT_RATE;
        System.out.println(getName()+" rented "+vehicle.toString()+" for "+days+". Total cost:"+cost);
    }

    @Override
    public List<Vehicle> getRentedVehicles() {
        return rentedVehicles;
    }
}
