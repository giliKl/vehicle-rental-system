package com.example.vehiclerental.vehicle;

/**
 * Represents a truck, which is a type of vehicle.
 * Rental cost includes both the base price and an extra fee
 * depending on the truck's capacity.
 */
public class Truck extends Vehicle {
    private int capacity;

    public Truck(String licensePlate, String make, String model, double rentalPrice, int capacity) {
        super(licensePlate, make, model, rentalPrice);
        this.capacity = capacity;
    }

    /**
     * Calculates rental cost: base price + capacity surcharge.
     */
    @Override
    public double calculateRentalCost(int days) {
        return (rentalPrice * days) + (capacity * 10.0 * days);
    }

    @Override
    public String toString() {
        return super.toString() + " [Truck - Capacity: " + capacity + " tons]";
    }

}
