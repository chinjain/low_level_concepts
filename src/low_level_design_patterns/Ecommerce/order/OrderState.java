package low_level_design_patterns.Ecommerce.order;

public interface OrderState {
     void shipOrder(Order order);
    void deliverOrder(Order order);
    void cancelOrder(Order order);

}
