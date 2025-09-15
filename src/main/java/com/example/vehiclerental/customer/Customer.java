package com.example.vehiclerental.customer;

import com.example.vehiclerental.vehicle.Vehicle;
import java.util.List;

/**
 * Customer interface defines the contract for all customer types.
 * A customer can rent vehicles and retrieve a list of rented vehicles.
 */
public interface Customer {

    String getName();
    void rentVehicle(Vehicle vehicle, int days);
    List<Vehicle> getRentedVehicles();

}
