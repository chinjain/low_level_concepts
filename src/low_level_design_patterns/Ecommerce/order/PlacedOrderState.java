package low_level_design_patterns.Ecommerce.order;

public class PlacedOrderState implements OrderState{
    @Override
    public void shipOrder(Order order) {

    }

    @Override
    public void deliverOrder(Order order) {
        System.out.println(
                "❌ Cannot deliver");
    }

    @Override
    public void cancelOrder(Order order) {



    }
}
