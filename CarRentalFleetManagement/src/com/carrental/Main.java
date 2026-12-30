package com.carrental;

import java.util.Scanner;

import com.carrental.vehicle.VehicleManagement;
import com.carrental.customer.CustomerManagement;
import com.carrental.booking.BookingManagement;
import com.carrental.payment.PaymentManagement;
import com.carrental.fleet.FleetManagement;
import com.carrental.reports.Reports;

public class Main {
	
	public static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        System.out.println("======================================");
        System.out.println("     CAR RENTAL & FLEET MANAGEMENT");
        System.out.println("======================================");

        do {

            System.out.println("\n============== MAIN MENU ==============");

            System.out.println("1.  Add Vehicle");
            System.out.println("2.  Display All Vehicles");
            System.out.println("3.  Search Vehicle");
            System.out.println("4.  Update Vehicle Price");
            System.out.println("5.  Remove Vehicle");

            System.out.println("---------------------------------------");

            System.out.println("6.  Register Customer");
            System.out.println("7.  Display Customers");
            System.out.println("8.  Search Customer");

            System.out.println("---------------------------------------");

            System.out.println("9.  Create Booking");
            System.out.println("10. Display Bookings");
            System.out.println("11. Cancel Booking");

            System.out.println("---------------------------------------");

            System.out.println("12. Process Payment");

            System.out.println("---------------------------------------");

            System.out.println("13. Fleet Summary");
            System.out.println("14. Available Vehicles");

            System.out.println("---------------------------------------");

            System.out.println("15. Business Reports");

            System.out.println("---------------------------------------");

            System.out.println("0. Exit");

            System.out.println("=======================================");

            System.out.print("Enter Your Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    VehicleManagement.addVehicle();
                    break;

                case 2:
                    VehicleManagement.displayVehicles();
                    break;

                case 3:
                    VehicleManagement.searchVehicle();
                    break;

                case 4:
                    VehicleManagement.updateVehiclePrice();
                    break;

                case 5:
                    VehicleManagement.removeVehicle();
                    break;

                case 6:
                    CustomerManagement.addCustomer();
                    break;

                case 7:
                    CustomerManagement.displayCustomers();
                    break;

                case 8:
                    CustomerManagement.searchCustomer();
                    break;

                case 9:
                    BookingManagement.createBooking();
                    break;

                case 10:
                    BookingManagement.displayBookings();
                    break;

                case 11:
                    BookingManagement.cancelBooking();
                    break;

                case 12:
                    PaymentManagement.processPayment();
                    break;

                case 13:
                    FleetManagement.displayFleetDetails();
                    break;

                case 14:
                    FleetManagement.displayAvailableVehicles();
                    break;

                case 15:
                    Reports.displayReport();
                    break;

                case 0:
                    System.out.println("Thank you for using Car Rental System!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 0);

        sc.close();
    }
}
