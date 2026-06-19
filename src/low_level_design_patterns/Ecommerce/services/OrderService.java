package low_level_design_patterns.Ecommerce.services;

import low_level_design_patterns.BookMyShow.enums.PaymentMethod;
import low_level_design_patterns.Ecommerce.cart.CartItem;
import low_level_design_patterns.Ecommerce.cart.ShoppingCart;
import low_level_design_patterns.Ecommerce.model.Customer;
import low_level_design_patterns.Ecommerce.order.DeliveredState;
import low_level_design_patterns.Ecommerce.order.Order;
import low_level_design_patterns.Ecommerce.order.OrderState;
import low_level_design_patterns.Ecommerce.order.PlacedOrderState;
import low_level_design_patterns.inventory.service.InventoryService;

import java.util.List;
import java.util.Map;

public class OrderService {
    List<OrderState> orderStates = List.of(new PlacedOrderState(),new DeliveredState());

    private InventoryService inventoryService;
    private Map<String, Order> orders;

    public Order createOrder(Customer customer, ShoppingCart cart){

        if(cart.getItems().isEmpty()){
            System.out.println("Cart is empty!");
        }


        for(CartItem item : cart.getItems().values()){
            inventoryService.reserveStock(item.getProduct().getId(), item.getQuantity());
        }

        boolean paid = true;

        if(!paid){
            cart.getItems().values().forEach(item -> {
                inventoryService.release(item.getProduct().getId(),item.getQuantity());
            });
        }

        Order order = new Order(customer, cart);

        cart.getItems().values().forEach(item -> {
            inventoryService.deduct(item.getProduct().getId(), item.getQuantity());
        });

        orders.put(order.getId(), order);
        cart.clearCart();
        return order;
    }

    public void cancelOrder(String orderId){
        Order order = orders.get(orderId);

        if(order == null)
            System.out.println(
                    "No order present for cancel"
            );

        order.getItems().forEach(item -> {
            inventoryService.reserveStock(item.getProductId(), item.getQuantity());
        });

        order.cancelOrder();
    }
}
