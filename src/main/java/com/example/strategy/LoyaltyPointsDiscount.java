package com.example.strategy;

public class LoyaltyPointsDiscount implements DiscountStrategy {
    private double loyalityPoint;
    private Customer customer;

    public LoyaltyPointsDiscount(Customer customer) {
        this.loyalityPoint = loyalityPoint;
        this.customer = customer;
    }

    @Override
    public double applyDiscount(double price) {

        return price;
    }

    @Override
    public String getStrategyName() {
        return "Added loyality Points";
    }
}
