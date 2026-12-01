package com.tranquilonjoe.day10;

public class OrderNotificationService {

    private final NotificationService notificationService;

    public OrderNotificationService(
            NotificationService notificationService) {

        this.notificationService = notificationService;
    }

    public void notifyOrderConfirmation(
            String orderId, String email) {

        NotificationRequest request = new NotificationRequest(
                email,
                "Order confirmation",
                "Your order " + orderId + " is confirmed.",
                orderId
        );

        notificationService.send(request);
    }
}