package low_level_design_patterns.inventory.service;

import low_level_design_patterns.inventory.model.InventoryItem;
import low_level_design_patterns.inventory.model.Product;
import low_level_design_patterns.inventory.model.StockTransaction;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InventoryService {

    private static volatile InventoryService instance;

    private Map<String, InventoryItem> invetory = new ConcurrentHashMap<>();
    private List<StockTransaction> transactions = new ArrayList<>();

    private InventoryService() {}

    public static InventoryService getInstance() {
        if (instance == null) {
            synchronized (
                    InventoryService.class) {
                if (instance == null) {
                    instance =
                            new InventoryService();
                }
            }
        }
        return instance;
    }

    public void addProduct(Product product, int initialQty, int lowStock){
        invetory.put(product.getProductId(),  new InventoryItem(product, initialQty, lowStock));
    }


    public void reserveStock(String productId, int qty){
       InventoryItem item = getItem(productId);

       item.reserve(qty);

        System.out.println(
                "🔒 Reserved: "
                        + item.getProduct().getName()
                        + " × " + qty
                        + " | Available: "
                        + item.getAvailableQty());
    }

    public void release(String productId, int qty){
        InventoryItem item = getItem(productId);
        item.release(qty);

    }


    public void deduct(String productId, int qty){
        InventoryItem item = getItem(productId);

        item.deduct(qty);
        System.out.println(
                "📦 Sold: "
                        + item.getProduct().getName()
                        + " × " + qty);
    }

    public void addStock(String productId, int qty) {
        InventoryItem item = getItem(productId);

        item.addStock(qty);
        System.out.println(
                "➕ Restocked: "
                        + item.getProduct().getName()
                        + " × " + qty
                        + " | Available: "
                        + item.getAvailableQty());

    }

    private InventoryItem getItem(
            String productId) {
        InventoryItem item =
                invetory.get(productId);
        if (item == null) {
            throw new RuntimeException(
                    "Product not found: "
                            + productId);
        }
        return item;
    }

}
