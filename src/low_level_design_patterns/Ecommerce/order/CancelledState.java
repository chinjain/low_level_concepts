package low_level_design_patterns.Ecommerce.order;

public class CancelledState implements OrderState{
    @Override
    public void shipOrder(Order order) {

    }

    @Override
    public void deliverOrder(Order order) {

    }

    @Override
    public void cancelOrder(Order order) {

    }
}
