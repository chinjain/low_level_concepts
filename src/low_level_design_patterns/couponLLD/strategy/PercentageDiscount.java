package low_level_design_patterns.couponLLD.strategy;

import low_level_design_patterns.couponLLD.model.Coupon;
import low_level_design_patterns.couponLLD.model.Order;

public class PercentageDiscount implements DiscountStrategy{
    @Override
    public double calculate(Order order, Coupon coupon) {
        return order.getTotalamount()
                * coupon.getDiscountValue()
                / 100;
    }
}
