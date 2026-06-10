package se.lexicon;

public class Order {
    private final String customerName;
    private final String customerLastName;
    private final String itemName;
    private final int itemQuantity;
    private final double unitPrice;
    private final boolean isMember;

    public Order(String customerName, String customerLastName, String itemName, int itemQuantity, double unitPrice, boolean isMember){
        this.customerName = customerName;
        this.customerLastName = customerLastName;
        this.itemName = itemName;
        this.itemQuantity = itemQuantity;
        this.unitPrice = unitPrice;
        this.isMember = isMember;
    }

    public double getSubTotal(){
        return this.unitPrice * this.itemQuantity;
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
        System.out.printf("Customer  :        %s %s\n", this.customerName, this.customerLastName);
        System.out.printf("Item      :        %s x %d\n", this.itemName, this.itemQuantity);
        System.out.printf("Subtotal  :        %.2f SEK\n", getSubTotal());

        if (getDiscount() > 0){
            System.out.printf("Discount  :        -%.2f SEK\n", getDiscount());
        }
        System.out.printf("VAT       :        %.2f SEK\n", getVAT());
        System.out.println("------------------------------");
        System.out.printf("TOTAL     :        %.2f SEK\n", getTotal());
        System.out.println("==============================");
        System.out.println("   Thank you, " + customerName + " " + customerLastName + "!");
        System.out.println("   See you next time.");
        System.out.println("==============================");
    }

}
