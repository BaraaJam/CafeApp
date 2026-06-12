package se.lexicon;

import java.util.List;
import java.util.ArrayList;

public class Order {
    private final String customerName;
    private final String customerLastName;
    public final List<LineItem> items = new ArrayList<>();
    private final boolean isMember;

    public Order(String customerName, String customerLastName, boolean isMember){
        this.customerName = customerName;
        this.customerLastName = customerLastName;
        this.isMember = isMember;
    }

    public void addItem(LineItem item){
        this.items.add(item);
    }

    public double getSubTotal(){
        double subTotal = 0.0;
        for (LineItem item : this.items){
            subTotal += item.getLineTotal();
        }
        return subTotal;
    }

    public double getDiscount(){
        if (isMember){
            return getSubTotal() * 0.15;
        } else if (getSubTotal() > 150){
            return getSubTotal() * 0.10;
        } else {
            return 0.0;
        }
    }


    public double getVAT(){
        double  priceAfterDiscount = getSubTotal() - getDiscount();
        return priceAfterDiscount * 0.12;
    }

    public double getTotal(){
        return getSubTotal() - getDiscount() + getVAT();
    }

    public void printReceipt() {
        System.out.println("\n==============================");
        System.out.println("         LEXICON CAFE         ");
        System.out.println("==============================");
        System.out.printf("Customer :  %s %s\n", this.customerName, this.customerLastName);
        System.out.println("------------------------------");

        for (LineItem item : this.items){
            System.out.printf("%-11s x %d    %.2f SEK\n", item.getItemName(), item.getUnitQuantity(), item.getLineTotal());
        }

        System.out.println("------------------------------");
        System.out.printf("Subtotal :         %.2f SEK\n", getSubTotal());

        if (getDiscount() > 0){
            System.out.printf("Discount :         -%.2f SEK\n", getDiscount());
        }

        System.out.printf("VAT      :          %.2f SEK\n", getVAT());
        System.out.println("------------------------------");
        System.out.printf("TOTAL    :         %.2f SEK\n", getTotal());
        System.out.println("==============================");
        System.out.println("    Thank you, " + customerName + " " + customerLastName + "!");
        System.out.println("      See you next time.");
        System.out.println("==============================");
    }

    public String getCustomerName() {
        return this.customerName;
    }

    public String getCustomerLastName() {
        return this.customerLastName;
    }

    public ArrayList<LineItem> getItems() {
        return (ArrayList<LineItem>) this.items;
    }

}
