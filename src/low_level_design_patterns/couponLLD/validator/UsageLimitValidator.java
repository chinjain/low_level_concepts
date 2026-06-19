package low_level_design_patterns.couponLLD.validator;

import low_level_design_patterns.couponLLD.model.Coupon;
import low_level_design_patterns.couponLLD.model.Order;

public class UsageLimitValidator implements CouponValidator{
    @Override
    public void validate(Coupon coupon, Order order) {

        if(coupon.getCurrentUsage() >= coupon.getMaxUsageLimit()){
            coupon.setActive(false);
            throw new RuntimeException(
                    "Coupon usage limit reached!");
        }

    }
}
