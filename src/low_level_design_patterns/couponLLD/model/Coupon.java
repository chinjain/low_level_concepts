package low_level_design_patterns.couponLLD.model;

import low_level_design_patterns.couponLLD.enums.CouponType;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public class Coupon {

    private String couponId;
    private String code;
    private CouponType type;
    private double discountValue;
    private double minOrderAmount;
    private int maxUsageLimit;
    private int currentUsage;
    private LocalDate expiryDate;
    private boolean active;

    public Coupon(String code,
                  CouponType type,
                  double discountValue,
                  double minOrderAmount,
                  int maxUsageLimit,
                  LocalDate expiryDate) {
        this.couponId      = UUID.randomUUID()
                .toString();
        this.code          = code;
        this.type          = type;
        this.discountValue = discountValue;
        this.minOrderAmount= minOrderAmount;
        this.maxUsageLimit = maxUsageLimit;
        this.currentUsage  = 0;
        this.expiryDate    = expiryDate;
        this.active        = true;
    }

    public void incrementUsage() {
        this.currentUsage++;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public String getCouponId()       { return couponId; }
    public String getCode()           { return code; }
    public CouponType getType()       { return type; }
    public double getDiscountValue()  { return discountValue; }
    public double getMinOrderAmount() { return minOrderAmount; }
    public int getMaxUsageLimit()     { return maxUsageLimit; }
    public int getCurrentUsage()      { return currentUsage; }
    public LocalDate getExpiryDate()  { return expiryDate; }
    public boolean isActive()         { return active; }
}
