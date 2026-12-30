
package com.carrental.model;

public class Booking {

    private int bookingId;
    private int customerId;
    private int vehicleId;
    private int rentalDays;
    private double totalAmount;
    private String bookingStatus;

    public Booking(int bookingId, int customerId,
                   int vehicleId, int rentalDays,
                   double totalAmount) {

        this.bookingId = bookingId;
        this.customerId = customerId;
        this.vehicleId = vehicleId;
        this.rentalDays = rentalDays;
        this.totalAmount = totalAmount;
        this.bookingStatus = "Active";
    }

    public int getBookingId() {
        return bookingId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public int getRentalDays() {
        return rentalDays;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public String getBookingStatus() {
        return bookingStatus;
    }

    public void setBookingStatus(String bookingStatus) {
        this.bookingStatus = bookingStatus;
    }

    public void displayBooking() {

        System.out.println("Booking ID   : " + bookingId);
        System.out.println("Customer ID  : " + customerId);
        System.out.println("Vehicle ID   : " + vehicleId);
        System.out.println("Rental Days  : " + rentalDays);
        System.out.println("Total Amount : Rs." + totalAmount);
        System.out.println("Status       : " + bookingStatus);

        System.out.println("--------------------------------");
    }
}
