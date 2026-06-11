package se.lexicon;

public class LineItem {
    private final String itemName;
    private final double unitPrice;
    private final int unitQuantity;

    public LineItem(String itemName, double unitPrice, int unitQuantity){
        this.itemName = itemName;
        this.unitPrice = unitPrice;
        this.unitQuantity = unitQuantity;
    }

    public double getLineTotal(){
        return this.unitQuantity * this.unitPrice;
    }

    public String getItemName() {
        return this.itemName;
    }

    public int getUnitQuantity() {
        return this.unitQuantity;
    }
}
