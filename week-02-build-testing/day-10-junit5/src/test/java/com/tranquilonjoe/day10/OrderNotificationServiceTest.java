package com.tranquilonjoe.day10;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderNotificationServiceTest {

    @Mock
    private NotificationService notificationService;

    @InjectMocks
    private OrderNotificationService orderNotificationService;

    @Test
    void shouldSendCorrectOrderConfirmation() {

        // Arrange
        String orderId = "ORD-101";
        String email = "customer@example.com";

        ArgumentCaptor<NotificationRequest> captor =
                ArgumentCaptor.forClass(NotificationRequest.class);

        // Act
        orderNotificationService.notifyOrderConfirmation(
                orderId, email
        );

        // Verify and capture
        verify(notificationService).send(captor.capture());

        NotificationRequest request = captor.getValue();

        // Assert
        assertAll(
                () -> assertEquals(email, request.email()),
                () -> assertEquals(orderId, request.orderId()),
                () -> assertEquals(
                        "Order confirmation", request.subject()
                ),
                () -> assertEquals(
                        "Your order ORD-101 is confirmed.",
                        request.message()
                )
        );
    }
}