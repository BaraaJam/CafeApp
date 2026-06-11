package se.lexicon;

import java.util.Scanner;

public class CafeApp {

    private static final String[] ITEM_NAMES = {"Espresso", "Cappuccino", "Latte", "Croissant", "Sandwich"};
    private static final double[] ITEM_PRICES = {25.00, 35.00, 40.00, 30.00, 55.00};

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int dailyTotalCustomers = 0;
        double dailyTotalRevenue = 0;

        while (true) {

            System.out.print("Welcome! What is your Firstname? (or type 'done' to close): ");
            String rawCustomerName = input.nextLine();

            if (rawCustomerName.equalsIgnoreCase("done")) {
                break;
            }

            dailyTotalCustomers++;

            System.out.print("And your Lastname? ");
            String rawCustomerLastName = input.nextLine();

            String customerName = rawCustomerName.substring(0, 1).toUpperCase() + rawCustomerName.substring(1).toLowerCase();
            String customerLastName = rawCustomerLastName.substring(0, 1).toUpperCase() + rawCustomerLastName.substring(1).toLowerCase();

            System.out.println("Hi " + customerName + " " + customerLastName + "! Here is our menu:");

            printMenu();

            String loyalty = getValidLoyaltyStatus(input);
            boolean isMember = loyalty.equalsIgnoreCase("yes");

            Order currentOrder = new Order(customerName, customerLastName, isMember);

            while (true) {
                int itemNumber = getValidItemNumber(input);

                if (itemNumber == 0) {
                    break;
                }

                int itemQuantity = getValidQuantity(input);

                String itemName = ITEM_NAMES[itemNumber - 1];
                double unitPrice = ITEM_PRICES[itemNumber - 1];

                LineItem newItem = new LineItem(itemName, unitPrice, itemQuantity);
                System.out.println(newItem.getItemName() + " x " +newItem.getUnitQuantity() + " added.");
                currentOrder.addItem(newItem);
            }

            currentOrder.printReceipt();
            dailyTotalRevenue += currentOrder.getTotal();

        }

        printEndReport(dailyTotalCustomers, dailyTotalRevenue);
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

    private static int getValidItemNumber(Scanner input){
        while (true){
            try {
                System.out.print("Enter item number(1-" + ITEM_NAMES.length + ", or 0 to finish): ");
                int itemNumber = input.nextInt();
                input.nextLine();

                if (itemNumber >= 0 && itemNumber <= ITEM_NAMES.length) {
                    return itemNumber;
                } else {
                    System.out.println("Error: Invalid choice. Please pick a number between (1-" + ITEM_NAMES.length + ")");
                }
            } catch (java.util.InputMismatchException e){
                System.out.println("Error: That is not a valid number. Try again!");
                input.nextLine();
            }
        }
    }

    private static int getValidQuantity(Scanner input) {
        while (true) {
            try {
                System.out.print("How many? ");
                int quantity = input.nextInt();
                input.nextLine();

                if (quantity > 0) {
                    return quantity;
                } else {
                    System.out.println("Error: Quantity must be 1 or more.");
                }
            } catch (java.util.InputMismatchException e) {
                System.out.println("Error: That is not a valid number. Try again!");
                input.nextLine();
            }
        }
    }

    private static String getValidLoyaltyStatus(Scanner input){
        while (true){
            System.out.print("Loyalty member? (yes/no): ");
            String loyalty = input.nextLine();

            if (loyalty.equalsIgnoreCase("yes") || loyalty.equalsIgnoreCase("no")) {
                return loyalty;
            } else {
                System.out.println("Error: Please type exactly 'yes' or 'no'.");
            }

        }
    }

    private static void printEndReport(int dailyTotalCustomers, double dailyTotalRevenue){
        System.out.println("\n==============================");
        System.out.println("      END OF DAY REPORT       ");
        System.out.println("==============================");
        System.out.println("Customers served : " + dailyTotalCustomers);
        System.out.printf("Total revenue    : %.2f SEK\n", dailyTotalRevenue);
        System.out.println("==============================");
    }
}

