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

            int itemNumber = getValidItemNumber(input);
            int itemQuantity = getValidQuantity(input);
            String loyalty = getValidLoyaltyStatus(input);



            String itemName = ITEM_NAMES[itemNumber - 1];
            double unitPrice = ITEM_PRICES[itemNumber - 1];

            boolean isMember = loyalty.equalsIgnoreCase("yes");

            double subTotal = calculateSubtotal(unitPrice, itemQuantity);
            double discount = calculateDiscount(subTotal, isMember);
            double vat = calculateVAT(subTotal, discount);
            double total = subTotal - discount + vat;

            dailyTotalRevenue = dailyTotalRevenue + total;

            printReceipt(customerName, customerLastName, itemName, itemQuantity, subTotal, discount, vat, total);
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
                System.out.print("Enter item number(1-" + ITEM_NAMES.length + "): ");
                int itemNumber = input.nextInt();
                input.nextLine();

                if (itemNumber >= 1 && itemNumber <= ITEM_NAMES.length) {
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
        System.out.println("\n==============================");
        System.out.println("         LEXICON CAFE         ");
        System.out.println("==============================");
        System.out.printf("Customer  :        %s %s\n", customerName, customerLastName);
        System.out.printf("Item      :        %s x %d\n", itemName, itemQuantity);
        System.out.printf("Subtotal  :        %.2f SEK\n", subTotal);

        if (discount > 0){
            System.out.printf("Discount  :        -%.2f SEK\n", discount);
        }
        System.out.printf("VAT       :        %.2f SEK\n", vat);
        System.out.println("------------------------------");
        System.out.printf("TOTAL     :        %.2f SEK\n", total);
        System.out.println("==============================");
        System.out.println("   Thank you, " + customerName + " " + customerLastName + "!");
        System.out.println("   See you next time.");
        System.out.println("==============================");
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

