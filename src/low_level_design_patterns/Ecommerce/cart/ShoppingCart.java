package low_level_design_patterns.Ecommerce.cart;

import low_level_design_patterns.Ecommerce.model.Product;

import java.util.LinkedHashMap;
import java.util.Map;

public class ShoppingCart {

    private Map<String, CartItem> items;


    public ShoppingCart(){
        this.items = new LinkedHashMap<>();
    }


    public void addItem(Product product, int qty){
        String id = product.getId();

        if(items.containsKey(id)){
            items.get(id).incrementQty(qty);
        }else{
            items.put(id, new CartItem(product,qty));
        }
        System.out.println("✅ Added: " + product.getName() + " × " + qty + " @ ₹" + product.getPrice());
    }

    public void removeItem(String productId){

        if(items.containsKey(productId)){
            Product product = items.get(productId).getProduct();
            System.out.println("✅ Added: " + items.get(productId).getProduct().getName() + " × " + items.get(productId).getQuantity() + " @ ₹" + product.getPrice());
            items.remove(productId);
        }
    }

    public void updateItem(
            String productId,
            int qty) {
        if (qty <= 0) {
            removeItem(productId);
            return;
        }
        if (items.containsKey(productId)) {
            items.get(productId)
                    .setQuantity(qty);
        }
    }

    public double calculateTotal(){
        return items.values()
                .stream()
                .mapToDouble(CartItem::getSubTotal)
                .sum();
    }

    public void clearCart(){
        items.clear();
        System.out.println(
                "🛒 Cart cleared.");
    }

    public Map<String, CartItem> getItems() {
        return items;
    }
}
