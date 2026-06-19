package low_level_design_patterns.couponLLD.strategy;

import low_level_design_patterns.couponLLD.model.Coupon;
import low_level_design_patterns.couponLLD.model.Order;

public class FlatDiscount implements DiscountStrategy{
    @Override
    public double calculate(Order order, Coupon coupon) {
        return  Math.min(order.getTotalamount(), coupon.getDiscountValue());
    }
}
