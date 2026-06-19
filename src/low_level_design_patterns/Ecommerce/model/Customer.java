package low_level_design_patterns.Ecommerce.model;

import low_level_design_patterns.Ecommerce.cart.ShoppingCart;

import java.util.UUID;

public class Customer {

    private String id;
    private String name;
    private Address address;
    private ShoppingCart cart;

    public Customer(String name,
                    String email,
                    Address address) {

        this.id = UUID.randomUUID().toString();
        this.name    = name;
        this.address = address;
        this.cart    = new ShoppingCart();
    }

    public Address getAddress() {
        return address;
    }

    public String getCustomerId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public ShoppingCart getCart() {
        return cart;
    }
}
