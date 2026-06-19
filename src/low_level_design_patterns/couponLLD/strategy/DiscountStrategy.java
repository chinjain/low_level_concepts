package low_level_design_patterns.couponLLD.strategy;

import low_level_design_patterns.couponLLD.model.Coupon;
import low_level_design_patterns.couponLLD.model.Order;

public interface DiscountStrategy {

    double calculate(Order order, Coupon coupon);
}
