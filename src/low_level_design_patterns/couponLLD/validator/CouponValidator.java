package low_level_design_patterns.couponLLD.validator;

import low_level_design_patterns.couponLLD.model.Coupon;
import low_level_design_patterns.couponLLD.model.Order;

public interface CouponValidator {
    void validate(Coupon coupon, Order order);
}
