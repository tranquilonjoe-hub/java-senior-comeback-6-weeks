package com.tranquilonjoe.day10;

public class OrderService {

    private final PaymentGateway paymentGateway;

    public OrderService() {
        this.paymentGateway = null;
    }

    public OrderService(PaymentGateway paymentGateway) {
        this.paymentGateway = paymentGateway;
    }

    public double calculateTotal(double price, int quantity) {

        if (price <= 0) {
            throw new IllegalArgumentException(
                    "Price must be greater than zero"
            );
        }

        if (quantity <= 0) {
            throw new IllegalArgumentException(
                    "Quantity must be greater than zero"
            );
        }

        return price * quantity;
    }

    public boolean processPayment(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Payment amount must be greater than zero"
            );
        }

        if (paymentGateway == null) {
            throw new IllegalStateException(
                    "Payment gateway is not configured"
            );
        }

        return paymentGateway.charge(amount);
    }

}