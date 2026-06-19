package low_level_design_patterns.couponLLD.service;

import low_level_design_patterns.couponLLD.enums.CouponType;
import low_level_design_patterns.couponLLD.model.Coupon;
import low_level_design_patterns.couponLLD.model.Order;
import low_level_design_patterns.couponLLD.strategy.BuyXGetY;
import low_level_design_patterns.couponLLD.strategy.DiscountStrategy;
import low_level_design_patterns.couponLLD.strategy.FlatDiscount;
import low_level_design_patterns.couponLLD.strategy.PercentageDiscount;
import low_level_design_patterns.couponLLD.validator.CouponValidator;
import low_level_design_patterns.couponLLD.validator.ExpiryValidator;
import low_level_design_patterns.couponLLD.validator.MinOrderValidator;
import low_level_design_patterns.couponLLD.validator.UsageLimitValidator;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CouponService {

    private List<CouponValidator> validators = List.of(
            new ExpiryValidator(),
            new MinOrderValidator(),
            new UsageLimitValidator());

    private Map<String, Coupon> coupons = new HashMap<>();

    private Map<CouponType, DiscountStrategy> strategies = Map.of(
            CouponType.FLAT, new FlatDiscount(),
            CouponType.PERCENTAGE, new PercentageDiscount(),
            CouponType.BUY_X_GET_Y, new BuyXGetY()
    );

    public void addCoupon(Coupon coupon) {
        coupons.put(coupon.getCode(),
                coupon);
    }

    public void applyCoupon(
            String code,
            Order order) {

        Coupon coupon = coupons.get(code);
        if(coupon == null){
            throw new RuntimeException("Invalid coupon: " + code);
        }

        validators.forEach(v -> v.validate(coupon,order));

        DiscountStrategy strategy = strategies.get(coupon.getType());

        double discount = strategy.calculate(order,coupon);

        double finalAmount = order.getTotalamount() - discount;
        coupon.incrementUsage();

        System.out.println("✅ Coupon applied: " + code);
        System.out.println(" Original: ₹" + order.getTotalamount());
        System.out.println(" Discount: ₹" + discount);
        System.out.println(" Final: ₹" + finalAmount);

    }


    }
