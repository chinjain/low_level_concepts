package low_level_design_patterns.inventory.model;

import low_level_design_patterns.inventory.enums.StockStatus;

public class InventoryItem {

    private Product product;
    private int availableQty;
    private int reservedQty;
    private int soldQty;
    private int lowStockThreshold;

    public InventoryItem(Product product,
            int initialQty,
            int lowStockThreshold) {
        this.product           = product;
        this.availableQty      = initialQty;
        this.reservedQty       = 0;
        this.soldQty           = 0;
        this.lowStockThreshold = lowStockThreshold;
    }

    public synchronized void reserve(int qty){
        if (availableQty < qty) {
            throw new RuntimeException(
                    "Insufficient stock: "
                            + product.getName());
        }

        availableQty -= qty;
        reservedQty += qty;
    }

    public synchronized void release(int qty){
        reservedQty -= qty;
        availableQty += qty;
    }

    public synchronized void deduct(
            int qty) {
        reservedQty -= qty;
        soldQty     += qty;
    }

    public synchronized void addStock(
            int qty) {
        availableQty += qty;
    }

    public boolean isLowStock() {
        return availableQty > 0
                && availableQty
                <= lowStockThreshold;
    }

    public boolean isOutOfStock() {
        return availableQty == 0;
    }

    public int getTotalStock() {
        return availableQty + reservedQty;
    }

    public StockStatus getStatus() {
        if (isOutOfStock())
            return StockStatus.OUT_OF_STOCK;
        if (isLowStock())
            return StockStatus.LOW_STOCK;
        return StockStatus.IN_STOCK;
    }

    public Product getProduct()      { return product; }
    public int getAvailableQty()     { return availableQty; }
    public int getReservedQty()      { return reservedQty; }
    public int getSoldQty()          { return soldQty; }
    public int getLowStockThreshold(){ return lowStockThreshold; }

}
