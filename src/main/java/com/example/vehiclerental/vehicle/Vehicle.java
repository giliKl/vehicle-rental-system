package com.example.vehiclerental.vehicle;

/**
 * Abstract base class representing a generic vehicle.
 * Provides common properties (license plate, make, model, rental price)
 * and defines the contract for calculating rental costs.
 */
public abstract class Vehicle {
    private String licensePlate;
    private String make;
    private String model;
    protected double rentalPrice;

    public Vehicle(String licensePlate, String make, String model, double rentalPrice) {
        this.licensePlate = licensePlate;
        this.make = make;
        this.model = model;
        this.rentalPrice = rentalPrice;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public String getMake() {
        return make;
    }

    public String getModel() {
        return model;
    }

    public double getRentalPrice() {
        return rentalPrice;
    }

    /**
     * Abstract method to calculate the rental cost.
     * Implemented differently by each vehicle type.
     *
     * @param days number of days rented
     * @return total rental cost
     */
    public abstract double calculateRentalCost(int days);

    @Override
    public String toString() {
        return "Vehicle{" +
                "licensePlate='" + licensePlate + '\'' +
                ", make='" + make + '\'' +
                ", model='" + model + '\'' +
                ", rentalPrice=" + rentalPrice +
                '}';
    }
}
