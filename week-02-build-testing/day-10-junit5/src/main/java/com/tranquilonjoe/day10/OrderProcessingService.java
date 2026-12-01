package com.tranquilonjoe.day10;

public class OrderProcessingService {

    private static final int MAX_NOTIFICATION_ATTEMPTS = 3;

    private final PaymentGateway paymentGateway;
    private final OrderRepository orderRepository;
    private final NotificationService notificationService;

    public OrderProcessingService(
            PaymentGateway paymentGateway,
            OrderRepository orderRepository,
            NotificationService notificationService) {

        this.paymentGateway = paymentGateway;
        this.orderRepository = orderRepository;
        this.notificationService = notificationService;
    }

    public OrderProcessingResult processOrder(Order order) {

        boolean paymentSuccessful =
                paymentGateway.charge(
                        order.amount().doubleValue()
                );

        if (!paymentSuccessful) {
            return OrderProcessingResult.PAYMENT_FAILED;
        }

        orderRepository.save(order);

        boolean notificationSuccessful =
                sendNotificationWithRetry(order);

        if (notificationSuccessful) {
            return OrderProcessingResult.ORDER_PLACED;
        }

        return OrderProcessingResult
                .ORDER_PLACED_NOTIFICATION_FAILED;
    }

    private boolean sendNotificationWithRetry(Order order) {

        NotificationRequest request = new NotificationRequest(
                order.email(),
                "Order confirmation",
                "Your order " + order.orderId() + " is confirmed.",
                order.orderId()
        );

        for (int attempt = 1;
             attempt <= MAX_NOTIFICATION_ATTEMPTS;
             attempt++) {

            try {

                notificationService.send(request);

                return true;

            } catch (TransientNotificationException exception) {

                if (attempt == MAX_NOTIFICATION_ATTEMPTS) {
                    return false;
                }
            }
        }

        return false;
    }


}