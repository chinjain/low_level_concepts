package low_level_design_patterns.Ecommerce.model;

import low_level_design_patterns.Ecommerce.enums.ProductCategory;

public class Product {

    private String id;
    private String name;
    private double price;
    private String description;
    private ProductCategory category;

    public Product(String id,
                   String name,
                   double price,
                   String description,
                   ProductCategory category) {
        this.id          = id;
        this.name        = name;
        this.price       = price;
        this.description = description;
        this.category    = category;
    }

    public String getId()                  { return id; }
    public String getName()                { return name; }
    public double getPrice()               { return price; }
    public String getDescription()         { return description; }
    public ProductCategory getCategory()   { return category; }
    public void setPrice(double price)     { this.price = price; }
}
