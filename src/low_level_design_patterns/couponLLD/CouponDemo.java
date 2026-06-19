package low_level_design_patterns.couponLLD;

import low_level_design_patterns.couponLLD.enums.CouponType;
import low_level_design_patterns.couponLLD.model.Coupon;
import low_level_design_patterns.couponLLD.model.Order;
import low_level_design_patterns.couponLLD.model.OrderItem;
import low_level_design_patterns.couponLLD.service.CouponService;

import java.time.LocalDate;
import java.util.List;

public class CouponDemo {
    public static void main(String[] args) {

        CouponService service = new CouponService();

        service.addCoupon(new Coupon(
                "FLAT100",
                CouponType.FLAT,
                100.0,   // ₹100 off
                500.0,   // min order ₹500
                1000,    // max 1000 uses
                LocalDate.now().plusDays(30)));

        service.addCoupon(new Coupon(
                "SAVE20",
                CouponType.PERCENTAGE,
                20.0,    // 20% off
                300.0,   // min order ₹300
                500,
                LocalDate.now().plusDays(10)));

        service.addCoupon(new Coupon(
                "BUY2GET1",
                CouponType.BUY_X_GET_Y,
                0,
                0,
                200,
                LocalDate.now().plusDays(7)));

        Order order = new Order(
                "U001",
                List.of(
                        new OrderItem(
                                "P1", "Lipstick", 500.0, 1),
                        new OrderItem(
                                "P2", "Foundation", 800.0, 1),
                        new OrderItem(
                                "P3", "Mascara", 300.0, 1)
                ));

        System.out.println("Order Total: ₹" + order.getTotalamount());
        System.out.println("\n=== FLAT100 ===");
        service.applyCoupon("FLAT100", order);

        System.out.println("\n=== BUY2GET1 ===");
        service.applyCoupon("BUY2GET1", order);

        System.out.println("\n=== INVALID ===");
        try {
            service.applyCoupon("FAKE123", order);
        } catch (RuntimeException e) {
            System.out.println("❌ " + e.getMessage());
        }

    }
}
