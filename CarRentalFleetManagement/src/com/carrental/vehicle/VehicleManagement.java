package com.carrental.vehicle;

import com.carrental.Main;
import java.util.ArrayList;
import java.util.Scanner;

import com.carrental.model.Vehicle;

public class VehicleManagement {

    public static ArrayList<Vehicle> vehicleList =
            new ArrayList<>();

    // Add vehicle
    public static void addVehicle() {

        System.out.print("Enter Vehicle ID: ");
        int id = Main.sc.nextInt();
        Main.sc.nextLine();

        if (findVehicle(id) != null) {
            System.out.println("Vehicle ID already exists!");
            return;
        }

        System.out.print("Enter Vehicle Name: ");
        String name = Main.sc.nextLine();

        System.out.print("Enter Vehicle Type: ");
        String type = Main.sc.nextLine();

        System.out.print("Enter Rent Per Day: ");
        double rent = Main.sc.nextDouble();

        if (rent <= 0) {
            System.out.println("Enter a valid rental amount.");
            return;
        }

        Vehicle vehicle = new Vehicle(id, name, type, rent);

        vehicleList.add(vehicle);

        System.out.println("Vehicle added successfully!");
    }

    // Display all vehicles
    public static void displayVehicles() {

        if (vehicleList.isEmpty()) {
            System.out.println("No vehicles available.");
            return;
        }

        for (Vehicle vehicle : vehicleList) {
            vehicle.displayVehicle();
        }
    }

    // Find vehicle using ID
    public static Vehicle findVehicle(int id) {

        for (Vehicle vehicle : vehicleList) {

            if (vehicle.getVehicleId() == id) {
                return vehicle;
            }
        }

        return null;
    }

    // Search vehicle
    public static void searchVehicle() {

        System.out.print("Enter Vehicle ID: ");
        int id = Main.sc.nextInt();

        Vehicle vehicle = findVehicle(id);

        if (vehicle != null) {
            System.out.println("Vehicle found!");
            vehicle.displayVehicle();
        } else {
            System.out.println("Vehicle not found.");
        }
    }

    // Update rental price
    public static void updateVehiclePrice() {

        System.out.print("Enter Vehicle ID: ");
        int id = Main.sc.nextInt();

        Vehicle vehicle = findVehicle(id);

        if (vehicle == null) {
            System.out.println("Vehicle not found.");
            return;
        }

        System.out.print("Enter New Rent Per Day: ");
        double newRent = Main.sc.nextDouble();

        if (newRent <= 0) {
            System.out.println("Invalid rental amount.");
            return;
        }

        if (!vehicle.isAvailable()) {
            System.out.println("Vehicle is currently booked.");
            return;
        }

        vehicle.setRentPerDay(newRent);

        System.out.println("Vehicle price updated successfully!");
    }

    // Remove vehicle
    public static void removeVehicle() {

        System.out.print("Enter Vehicle ID: ");
        int id = Main.sc.nextInt();

        Vehicle vehicle = findVehicle(id);

        if (vehicle == null) {
            System.out.println("Vehicle not found.");
            return;
        }

        if (!vehicle.isAvailable()) {
            System.out.println("Cannot remove a booked vehicle.");
            return;
        }

        vehicleList.remove(vehicle);

        System.out.println("Vehicle removed successfully!");
    }
}
