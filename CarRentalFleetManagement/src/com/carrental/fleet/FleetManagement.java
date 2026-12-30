package com.carrental.fleet;

import com.carrental.model.Vehicle;
import com.carrental.vehicle.VehicleManagement;

public class FleetManagement {

    // Display fleet information
    public static void displayFleetDetails() {

        int totalVehicles = VehicleManagement.vehicleList.size();

        int availableVehicles = 0;
        int bookedVehicles = 0;

        for (Vehicle vehicle : VehicleManagement.vehicleList) {

            if (vehicle.isAvailable()) {
                availableVehicles++;
            } else {
                bookedVehicles++;
            }
        }

        System.out.println("\n========= FLEET MANAGEMENT =========");

        System.out.println("Total Vehicles     : " + totalVehicles);
        System.out.println("Available Vehicles : " + availableVehicles);
        System.out.println("Booked Vehicles    : " + bookedVehicles);

        System.out.println("====================================");

        if (totalVehicles == 0) {
            System.out.println("Fleet is currently empty.");
        }
    }

    // Display only available vehicles
    public static void displayAvailableVehicles() {

        boolean found = false;

        System.out.println("\n======= AVAILABLE VEHICLES =======");

        for (Vehicle vehicle : VehicleManagement.vehicleList) {

            if (vehicle.isAvailable()) {

                vehicle.displayVehicle();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No available vehicles.");
        }
    }
}
