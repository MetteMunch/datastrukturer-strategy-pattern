package com.example.strategy;

public class FixedAmountDiscount implements DiscountStrategy {
    private double fixedDiscount;

    public FixedAmountDiscount(double fixedDiscount) {
        this.fixedDiscount = fixedDiscount;
    }

    @Override
    public double applyDiscount(double price) {
        if (price > fixedDiscount) {
            return price - fixedDiscount;
        }
        return price;

    }

    @Override
    public String getStrategyName() {
        return "Fixed Discount";
    }
}
