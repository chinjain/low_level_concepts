package low_level_design_patterns.Ecommerce.order;

import low_level_design_patterns.Ecommerce.cart.CartItem;
import low_level_design_patterns.Ecommerce.cart.ShoppingCart;
import low_level_design_patterns.Ecommerce.enums.OrderStatus;
import low_level_design_patterns.Ecommerce.model.Address;
import low_level_design_patterns.Ecommerce.model.Customer;
import low_level_design_patterns.Ecommerce.model.OrderLineItem;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class Order {

    private String orderId;
    private Customer customer;
    private LocalDateTime orderDateTime;
    private OrderState orderState;
    private Address shippingAddress;
    private String userId;
    private OrderStatus status;
    private List<OrderLineItem> items;
    private double totalAmount;

    public Order(Customer customer,
                 ShoppingCart cart) {

        this.orderId = UUID.randomUUID().toString();
        this.customer        = customer;
        this.shippingAddress = customer.getAddress();
        this.status = OrderStatus.PLACED;
        this.orderState = new PlacedOrderState();

        this.items = cart.getItems().values().stream().map(OrderLineItem::new).toList();

        this.totalAmount = items.stream().mapToDouble(OrderLineItem::getSubTotal).sum();
    }

    public void shipOrder(){
       orderState.shipOrder(this);
    }

    public void deliverOrder() {
        orderState.deliverOrder(this);
    }

    public void cancelOrder(){
        orderState.cancelOrder(this);
    }

    public void setState(OrderState state) {
        this.orderState = state;
    }

    public void setStatus(
            OrderStatus status) {
        this.status = status;
    }

    public String getId()                  { return orderId; }
    public Customer getCustomer()          { return customer; }
    public Address getShippingAddress()    { return shippingAddress; }
    public double getTotalAmount()         { return totalAmount; }
    public OrderStatus getStatus()         { return status; }
    public List<OrderLineItem> getItems()  { return items; }

}
