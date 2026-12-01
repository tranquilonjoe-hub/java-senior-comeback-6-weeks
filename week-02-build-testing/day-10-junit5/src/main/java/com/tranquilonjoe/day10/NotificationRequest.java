package com.tranquilonjoe.day10;

public record NotificationRequest(
        String email,
        String subject,
        String message,
        String orderId
) {
}
