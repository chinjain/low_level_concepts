package low_level_design_patterns.couponLLD.model;

public class OrderItem {

    private String productId;
    private String productName;
    private double amount;
    private int quantity;

    public OrderItem(String productId, String productName, double price, int quantity) {
        this.productId   = productId;
        this.productName = productName;
        this.amount     = price;
        this.quantity    = quantity;
    }

    public double getTotal(){
        return quantity * amount;
    }

    public String getProductId()   { return productId; }
    public String getProductName() { return productName; }
    public double getPrice()       { return amount; }
    public int getQuantity()       { return quantity; }
}
