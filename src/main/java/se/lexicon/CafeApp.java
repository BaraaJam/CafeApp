package se.lexicon;

import java.util.Scanner;

public class CafeApp {

    private static final String[] ITEM_NAMES = {"Espresso", "Cappuccino", "Latte", "Croissant", "Sandwich"};
    private static final double[] ITEM_PRICES = {25.00, 35.00, 40.00, 30.00, 55.00};

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Welcome! What is your Firstname? ");
        String rawCustomerName = input.nextLine();

        System.out.print("And your Lastname? ");
        String rawCustomerLastName = input.nextLine();

        String customerName = rawCustomerName.substring(0,1).toUpperCase() + rawCustomerName.substring(1).toLowerCase();
        String customerLastName = rawCustomerLastName.substring(0,1).toUpperCase() + rawCustomerLastName.substring(1).toLowerCase();

        System.out.println("Hi " + customerName + " " + customerLastName + "! Here is our menu:");

        printMenu();

        System.out.print("Enter item number(1-5): ");
        int itemNumber = input.nextInt();
        input.nextLine();

        System.out.print("How many? ");
        int itemQuantity = input.nextInt();
        input.nextLine();

        System.out.print("Loyalty member? (yes/no): ");
        String loyalty = input.nextLine();

        String itemName = ITEM_NAMES[itemNumber - 1];
        double unitPrice = ITEM_PRICES[itemNumber - 1];

        boolean isMember = loyalty.equalsIgnoreCase("yes");

        double subTotal = calculateSubtotal(unitPrice, itemQuantity);
        double discount = calculateDiscount(subTotal, isMember);
        double vat = calculateVAT(subTotal, discount);
        double total = subTotal - discount + vat;

        printReceipt(customerName, customerLastName, itemName, itemQuantity, subTotal, discount, vat, total);

        input.close();
    }

    private static void printMenu() {
        System.out.println("==============================");
        System.out.println("         Lexicon Cafe         ");
        System.out.println("==============================");

        for (int i=0; i < ITEM_NAMES.length; i++) {
            System.out.printf("%d. %-15s %.2f SEK\n", (i + 1), ITEM_NAMES[i], ITEM_PRICES[i]);
        }

        System.out.println("==============================");
    }

    private static double calculateSubtotal(double unitPrice,int itemQuantity){
        return unitPrice * itemQuantity;
    }

    private static double calculateDiscount(double subtotal,boolean isMember){
        if (isMember){
            return subtotal * 0.15;
        } else if (subtotal > 150){
            return subtotal * 0.10;
        } else {
            return 0.0;
        }
    }

    private static double calculateVAT(double subtotal,double discount){
        double  priceAfterDiscount = subtotal - discount;
        return priceAfterDiscount * 0.12;
    }

    private static void printReceipt(String customerName, String customerLastName, String itemName, int itemQuantity, double subTotal, double discount, double vat, double total) {
        System.out.println("==============================");
        System.out.println("         Lexicon Cafe         ");
        System.out.println("==============================");
        System.out.println("Customer:         " + customerName + " " + customerLastName);
        System.out.println("Item    :         " + itemName + " x " + itemQuantity);
        System.out.println("Subtotal:         " + subTotal + " SEK");

        if (discount > 0){
            System.out.println("Discount:        -" + discount + " SEK");
        }

        System.out.println("VAT     :         " + vat + " SEK");
        System.out.println("------------------------------");
        System.out.println("Total   :         " + total + " SEK");
        System.out.println("==============================");
        System.out.println("      Thank you " + customerName + " " + customerLastName + "  ");
        System.out.println("      See you next time.      ");
        System.out.println("==============================");
    }
}

