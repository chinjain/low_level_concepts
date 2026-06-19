package low_level_design_patterns.couponLLD.validator;

import low_level_design_patterns.couponLLD.model.Coupon;
import low_level_design_patterns.couponLLD.model.Order;

public class MinOrderValidator implements CouponValidator{
    @Override
    public void validate(Coupon coupon, Order order) {

        if(order.getTotalamount() < coupon.getMinOrderAmount()){
            throw new RuntimeException(
                    "Min order ₹"
                            + coupon.getMinOrderAmount()
                            + " required. "
                            + "Your cart: ₹"
                            + order.getTotalamount());
        }
    }
}
