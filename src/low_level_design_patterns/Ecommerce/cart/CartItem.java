package low_level_design_patterns.Ecommerce.cart;

import low_level_design_patterns.Ecommerce.model.Product;

public class CartItem {

    private Product product;
    private int qty;
    private double priceAtAddTime;

    public CartItem(Product product, int qty){
        this.product = product;
        this.qty = qty;
        this.priceAtAddTime = product.getPrice();
    }

    public double getSubTotal(){
        return product.getPrice() * qty;
    }

    public void incrementQty(int qty){
        this.qty +=  qty;
    }

    public Product getProduct()       { return product; }
    public int getQuantity()          { return qty; }
    public double getPrice()          { return priceAtAddTime; }
    public void setQuantity(int qty)  { this.qty = qty; }
}

