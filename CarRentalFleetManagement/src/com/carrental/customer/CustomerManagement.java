package com.carrental.customer;

import com.carrental.Main;
import java.util.ArrayList;
import java.util.Scanner;

import com.carrental.model.Customer;

public class CustomerManagement {

    public static ArrayList<Customer> customerList =
            new ArrayList<>();

    // Register customer
    public static void addCustomer() {

        System.out.print("Enter Customer ID: ");
        int id = Main.sc.nextInt();
        Main.sc.nextLine();

        if (findCustomer(id) != null) {
            System.out.println("Customer ID already exists!");
            return;
        }

        System.out.print("Enter Customer Name: ");
        String name = Main.sc.nextLine();

        System.out.print("Enter Phone Number: ");
        String phone = Main.sc.nextLine();

        System.out.print("Enter Email: ");
        String email = Main.sc.nextLine();

        Customer customer =
                new Customer(id, name, phone, email);

        customerList.add(customer);

        System.out.println("Customer registered successfully!");
    }

    // Display all customers
    public static void displayCustomers() {

        if (customerList.isEmpty()) {
            System.out.println("No customer records found.");
            return;
        }

        for (Customer customer : customerList) {
            customer.displayCustomer();
        }
    }

    // Search customer by ID
    public static Customer findCustomer(int id) {

        for (Customer customer : customerList) {

            if (customer.getCustomerId() == id) {
                return customer;
            }
        }

        return null;
    }

    public static void searchCustomer() {

        System.out.print("Enter Customer ID: ");
        int id = Main.sc.nextInt();

        Customer customer = findCustomer(id);

        if (customer != null) {
            customer.displayCustomer();
        } else {
            System.out.println("Customer not found.");
        }
    }
}
