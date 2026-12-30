package com.carrental.payment;

import com.carrental.Main;
import java.util.Scanner;

import com.carrental.model.Booking;
import com.carrental.booking.BookingManagement;

public class PaymentManagement {

    // Process payment
    public static void processPayment() {

        System.out.print("Enter Booking ID: ");
        int bookingId = Main.sc.nextInt();

        for (Booking booking : BookingManagement.bookingList) {

            if (booking.getBookingId() == bookingId) {

                if (booking.getBookingStatus().equals("Cancelled")) {
                    System.out.println("Cannot pay for a cancelled booking.");
                    return;
                }

                System.out.println("\n========= PAYMENT RECEIPT =========");

                System.out.println("Booking ID   : " + booking.getBookingId());
                System.out.println("Customer ID  : " + booking.getCustomerId());
                System.out.println("Vehicle ID   : " + booking.getVehicleId());
                System.out.println("Rental Days  : " + booking.getRentalDays());
                System.out.println("Total Amount : Rs." + booking.getTotalAmount());

                System.out.println("-----------------------------------");

                System.out.println("Select Payment Method");
                System.out.println("1. Cash");
                System.out.println("2. UPI");
                System.out.println("3. Card");

                System.out.print("Enter choice: ");
                int choice = Main.sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.println("Payment Method: Cash");
                        break;

                    case 2:
                        System.out.println("Payment Method: UPI");
                        break;

                    case 3:
                        System.out.println("Payment Method: Card");
                        break;

                    default:
                        System.out.println("Invalid payment method.");
                        return;
                }

                System.out.println("Payment completed successfully!");
                System.out.println("===================================");

                return;
            }
        }

        System.out.println("Booking not found.");
    }
}
