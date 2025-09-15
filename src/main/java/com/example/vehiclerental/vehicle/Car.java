package com.example.vehiclerental.vehicle;

/**
 * Represents a car, which is a type of vehicle.
 * Rental cost is simply the base price multiplied by the number of days.
 */
public  class Car extends Vehicle{
    private String type;

    public Car(String licensePlate, String make, String model, double rentalPrice, String type) {
        super(licensePlate, make, model, rentalPrice);
        this.type = type;
    }

    /**
     * Calculates rental cost: base price * number of days.
     */
    @Override
    public double calculateRentalCost(int days) {
        return rentalPrice * days;
    }

    @Override
    public String toString() {
        return super.toString()+ " [Car - " + type + "]";
    }

}
