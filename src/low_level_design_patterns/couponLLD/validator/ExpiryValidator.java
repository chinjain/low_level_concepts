package low_level_design_patterns.couponLLD.validator;

import low_level_design_patterns.couponLLD.model.Coupon;
import low_level_design_patterns.couponLLD.model.Order;

import java.time.LocalDate;

public class ExpiryValidator implements CouponValidator{

    @Override
    public void validate(Coupon coupon, Order order) {
        if(!coupon.isActive()){
            throw new RuntimeException(
                    "Coupon is inactive!");
        }

        if(coupon.getExpiryDate().isBefore(LocalDate.now())){
            throw new RuntimeException(
                    "Coupon expired!");
        }
    }
}
