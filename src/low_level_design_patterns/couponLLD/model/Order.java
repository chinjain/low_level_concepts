package low_level_design_patterns.couponLLD.model;

import java.util.List;
import java.util.UUID;

public class Order {

    private String orderId;
    private List<OrderItem> items;
    private String userId;

    public Order(String userId,
                 List<OrderItem> items) {
        this.orderId = UUID.randomUUID()
                .toString();
        this.userId  = userId;
        this.items   = items;
    }

    public double getTotalamount(){
        return items.stream().mapToDouble(OrderItem::getTotal).sum();
    }

    public int getTotalItems(){
        return items.stream().mapToInt(OrderItem::getQuantity).sum();
    }

    public String getOrderId()        { return orderId; }
    public String getUserId()         { return userId; }
    public List<OrderItem> getItems() { return items; }
}
