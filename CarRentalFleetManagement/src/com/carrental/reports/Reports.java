package com.carrental.reports;

import com.carrental.vehicle.VehicleManagement;
import com.carrental.customer.CustomerManagement;
import com.carrental.booking.BookingManagement;
import com.carrental.model.Booking;

public class Reports {

    public static void displayReport() {

        int totalVehicles =
                VehicleManagement.vehicleList.size();

        int totalCustomers =
                CustomerManagement.customerList.size();

        int totalBookings =
                BookingManagement.bookingList.size();

        int activeBookings = 0;
        int cancelledBookings = 0;

        double totalBookingValue = 0;

        for (Booking booking : BookingManagement.bookingList) {

            if (booking.getBookingStatus().equals("Active")) {

                activeBookings++;

                totalBookingValue += booking.getTotalAmount();

            } else {

                cancelledBookings++;
            }
        }

        System.out.println("\n========== BUSINESS REPORT ==========");

        System.out.println("Total Vehicles       : " + totalVehicles);

        System.out.println("Total Customers      : " + totalCustomers);

        System.out.println("Total Bookings       : " + totalBookings);

        System.out.println("Active Bookings      : " + activeBookings);

        System.out.println("Cancelled Bookings   : " + cancelledBookings);

        System.out.println("Total Booking Value  : Rs." + totalBookingValue);

        System.out.println("=====================================");
    }
}
