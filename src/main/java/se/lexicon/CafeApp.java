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

    }

    private static void printMenu() {
        System.out.println("==============================");
        System.out.println("         Lexicon Cafe         ");
        System.out.println("==============================");

        for (int i=0; i<=4; i++) {
            System.out.printf("%d. %-15s %.2f SEK\n", (i + 1), ITEM_NAMES[i], ITEM_PRICES[i]);
        }

        System.out.println("==============================");
    }
}

