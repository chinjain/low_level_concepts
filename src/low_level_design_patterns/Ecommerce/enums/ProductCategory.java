package low_level_design_patterns.Ecommerce.enums;

public enum ProductCategory {
    CLOTHING,
    HOME_GOODS,
    GROCERY,
    ELECTRONICS,
    BOOKS;

    public String valueOf() {
        return this.name();
    }
}
