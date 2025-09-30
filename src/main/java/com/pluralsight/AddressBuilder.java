package com.pluralsight;

import java.util.Scanner;

public class AddressBuilder {
    public static void main(String[] args) {

        // Declaration of scanner called scan
        Scanner scan = new Scanner(System.in);

        // Prompt asking the user to enter their name
        System.out.print("Please enter your name: ");
        String custName =  scan.nextLine();

        // Billing information

        // 4 Prompts asking the user to enter billing street,
        // city, state, and zip
        System.out.print("Billing Street: ");
        String billingStreet =  scan.nextLine();

        System.out.print("Billing City: ");
        String billingCity =  scan.nextLine();

        System.out.print("Billing State: ");
        String billingState =  scan.nextLine();

        System.out.print("Billing Zip: ");
        String billingZip =  scan.nextLine();

        // Shipping information

        // 4 Prompts asking the user to enter shipping street,
        // city, state, and zip
        System.out.print("Shipping Street: ");
        String shippingStreet =  scan.nextLine();

        System.out.print("Shipping City: ");
        String shippingCity =  scan.nextLine();

        System.out.print("Shipping State: ");
        String shippingState =  scan.nextLine();

        System.out.print("Shipping Zip: ");
        String shippingZip =  scan.nextLine();

        // Declaration of string builder for info collected from billing
        StringBuilder billingAddresses = new StringBuilder();

        billingAddresses.append(billingStreet + "\n");
        billingAddresses.append(billingCity);
        billingAddresses.append(", " + billingState + " ");
        billingAddresses.append(billingZip);

        // Declaration of string builder for info collected from shipping
        StringBuilder shippingAddresses = new StringBuilder();

        shippingAddresses.append(shippingStreet + "\n");
        shippingAddresses.append(shippingCity);
        shippingAddresses.append(", " + shippingState + " ");
        shippingAddresses.append( shippingZip);

        // Declaration of custBilling and custShipping
        // These are the now combined strings using .append
        String custBilling = billingAddresses.toString();
        String custShipping = shippingAddresses.toString();

        // System print out for customers name, billing address info,
        // and shipping address info
        System.out.println(custName + "\n");
        System.out.println("Billing Address:\n" + custBilling + "\n");
        System.out.println("Shipping Address:\n" + custShipping);

    }
}
