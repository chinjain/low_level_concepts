package low_level_design_patterns.Ecommerce.model;

import low_level_design_patterns.Ecommerce.cart.CartItem;

public class OrderLineItem {
    private String productId;
    private String productName;
    private int quantity;
    private double priceAtPurchase;

    public OrderLineItem(CartItem cartItem){
        this.productId = cartItem.getProduct().getId();
        this.productName     = cartItem.getProduct().getName();
        this.quantity = cartItem.getQuantity();
        this.priceAtPurchase = cartItem.getProduct().getPrice();
    }

    public double getSubTotal() {
        return priceAtPurchase * quantity;
    }

    public String getProductId()        { return productId; }
    public String getProductName()      { return productName; }
    public int getQuantity()            { return quantity; }
    public double getPriceAtPurchase()  { return priceAtPurchase; }
}
