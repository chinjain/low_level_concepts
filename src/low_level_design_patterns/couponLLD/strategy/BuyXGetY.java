package low_level_design_patterns.couponLLD.strategy;

import low_level_design_patterns.couponLLD.model.Coupon;
import low_level_design_patterns.couponLLD.model.Order;
import low_level_design_patterns.couponLLD.model.OrderItem;

public class BuyXGetY implements DiscountStrategy{
    @Override
    public double calculate(Order order, Coupon coupon) {
        if (order.getTotalItems() < 2) {
            return 0.0;
        }

        return order.getItems().stream()
                .mapToDouble(OrderItem::getPrice)
                .min()
                .orElse(0.0);
    }
}
