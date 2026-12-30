package com.carrental.booking;

import com.carrental.Main;
import java.util.ArrayList;
import java.util.Scanner;

import com.carrental.model.Booking;
import com.carrental.model.Customer;
import com.carrental.model.Vehicle;
import com.carrental.vehicle.VehicleManagement;
import com.carrental.customer.CustomerManagement;

public class BookingManagement {

    public static ArrayList<Booking> bookingList =
            new ArrayList<>();

    static int nextBookingId = 1001;

    // Create booking
    public static void createBooking() {

        System.out.print("Enter Customer ID: ");
        int customerId = Main.sc.nextInt();

        Customer customer =
                CustomerManagement.findCustomer(customerId);

        if (customer == null) {
            System.out.println("Customer not found. Register first.");
            return;
        }

        System.out.print("Enter Vehicle ID: ");
        int vehicleId = Main.sc.nextInt();

        Vehicle vehicle =
                VehicleManagement.findVehicle(vehicleId);

        if (vehicle == null) {
            System.out.println("Vehicle not found.");
            return;
        }

        if (!vehicle.isAvailable()) {
            System.out.println("Vehicle is already booked.");
            return;
        }

        System.out.print("Enter Number of Rental Days: ");
        int days = Main.sc.nextInt();

        if (days <= 0) {
            System.out.println("Invalid rental days.");
            return;
        }

        double amount = vehicle.getRentPerDay() * days;

        Booking booking = new Booking(
                nextBookingId,
                customerId,
                vehicleId,
                days,
                amount
        );

        bookingList.add(booking);

        vehicle.setAvailable(false);

        System.out.println("\nBooking created successfully!");
        System.out.println("Booking ID: " + nextBookingId);
        System.out.println("Customer: " + customer.getCustomerName());
        System.out.println("Vehicle: " + vehicle.getVehicleName());
        System.out.println("Total Amount: Rs." + amount);

        nextBookingId++;
    }

    // Display all bookings
    public static void displayBookings() {

        if (bookingList.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }

        for (Booking booking : bookingList) {
            booking.displayBooking();
        }
    }

    // Cancel booking
    public static void cancelBooking() {

        System.out.print("Enter Booking ID: ");
        int id = Main.sc.nextInt();

        for (Booking booking : bookingList) {

            if (booking.getBookingId() == id) {

                if (booking.getBookingStatus().equals("Cancelled")) {
                    System.out.println("Booking already cancelled.");
                    return;
                }

                booking.setBookingStatus("Cancelled");

                Vehicle vehicle =
                        VehicleManagement.findVehicle(
                                booking.getVehicleId()
                        );

                if (vehicle != null) {
                    vehicle.setAvailable(true);
                }

                System.out.println("Booking cancelled successfully!");
                return;
            }
        }

        System.out.println("Booking not found.");
    }
}
