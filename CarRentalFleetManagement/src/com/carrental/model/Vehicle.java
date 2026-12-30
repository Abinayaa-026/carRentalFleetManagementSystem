package com.carrental.model;

public class Vehicle {

    private int vehicleId;
    private String vehicleName;
    private String vehicleType;
    private double rentPerDay;
    private boolean available = true;

    // Constructor
    public Vehicle(int vehicleId, String vehicleName,
                   String vehicleType, double rentPerDay) {

        this.vehicleId = vehicleId;
        this.vehicleName = vehicleName;
        this.vehicleType = vehicleType;
        this.rentPerDay = rentPerDay;
    }

    // Getters
    public int getVehicleId() {
        return vehicleId;
    }

    public String getVehicleName() {
        return vehicleName;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public double getRentPerDay() {
        return rentPerDay;
    }

    public boolean isAvailable() {
        return available;
    }

    // Setters
    public void setRentPerDay(double rentPerDay) {
        this.rentPerDay = rentPerDay;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    // Display vehicle details
    public void displayVehicle() {

        System.out.println("----------------------------");
        System.out.println("Vehicle ID   : " + vehicleId);
        System.out.println("Vehicle Name : " + vehicleName);
        System.out.println("Vehicle Type : " + vehicleType);
        System.out.println("Rent Per Day : Rs." + rentPerDay);

        if (available) {
            System.out.println("Status       : Available");
        } else {
            System.out.println("Status       : Booked");
        }

        System.out.println("----------------------------");
    }
}
