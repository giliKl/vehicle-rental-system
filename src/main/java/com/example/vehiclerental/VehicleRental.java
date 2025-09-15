package com.example.vehiclerental;

import com.example.vehiclerental.customer.CorporateCustomer;
import com.example.vehiclerental.customer.Customer;
import com.example.vehiclerental.customer.RegularCustomer;
import com.example.vehiclerental.vehicle.Car;
import com.example.vehiclerental.vehicle.Truck;
import com.example.vehiclerental.vehicle.Vehicle;

import java.util.Arrays;
import java.util.List;

public class VehicleRental {
    public static void main(String[] args){
        // Create vehicles
        Vehicle car1 = new Car("123-456", "Toyota", "Corolla", 100, "Sedan");
        Vehicle car2 = new Car("234-567", "Honda", "Civic", 120, "Hatchback");
        Vehicle truck1 = new Truck("345-678", "Volvo", "FH", 200, 5);

        // Create customers
        Customer customer1  = new RegularCustomer("Alice"); // Regular customer with no discount
        Customer customer2  = new CorporateCustomer("Bob", "TechCorp"); // Corporate customer with potential benefits

        // Process rentals
        System.out.println("\n=== Processing Rentals ===");
        customer1 .rentVehicle(car1, 3);// Alice rents a car for 3 days
        customer2.rentVehicle(car2,15);
        customer2.rentVehicle(truck1, 2);

        // Print rental results
        System.out.println("\n=== Rental Results ===");
        customer1.getRentedVehicles().forEach(v->System.out.println(customer1.getName() + " rented -> " + v));
        customer2.getRentedVehicles().forEach(v->System.out.println(customer2.getName() + " rented -> " + v));

        // Demonstrate polymorphism
        System.out.println("\n=== Polymorphism Demo ===");
        List<Vehicle> vehicles = Arrays.asList(car1, car2, truck1);
        for (Vehicle v : vehicles) {
            System.out.println(v.getMake() + " " + v.getModel() +
                    " cost for 3 days: " + v.calculateRentalCost(3));
        }
    }
}
