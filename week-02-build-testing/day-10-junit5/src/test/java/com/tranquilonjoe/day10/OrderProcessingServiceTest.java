package com.tranquilonjoe.day10;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.exceptions.verification.NoInteractionsWanted;
import org.mockito.exceptions.verification.VerificationInOrderFailure;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderProcessingServiceTest {

    @Mock
    private PaymentGateway paymentGateway;

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private NotificationService notificationService;

    @InjectMocks
    private OrderProcessingService orderProcessingService;

    @Captor
    private ArgumentCaptor<NotificationRequest> notificationCaptor;

    private Order order;

    @BeforeEach
    void setUp() {

        order = new Order(
                "ORD-101",
                "customer@example.com",
                new BigDecimal("5000.00")
        );
    }

    @Test
    void shouldProcessOrderSuccessfully() {

        // Arrange
        when(paymentGateway.charge(5000.0))
                .thenReturn(true);

        // Act
        OrderProcessingResult result =
                orderProcessingService.processOrder(order);

        // Assert
        assertEquals(
                OrderProcessingResult.ORDER_PLACED,
                result
        );

        // Verify
        verify(paymentGateway).charge(5000.0);

        verify(orderRepository).save(order);

        verify(notificationService)
                .send(notificationCaptor.capture());

        NotificationRequest request =
                notificationCaptor.getValue();

        assertAll(
                () -> assertEquals(
                        order.email(), request.email()
                ),
                () -> assertEquals(
                        order.orderId(), request.orderId()
                ),
                () -> assertEquals(
                        "Order confirmation", request.subject()
                ),
                () -> assertEquals(
                        "Your order ORD-101 is confirmed.",
                        request.message()
                )
        );
    }

    @Test
    void shouldNotSaveOrderWhenPaymentFails() {

        // Arrange
        when(paymentGateway.charge(5000.0))
                .thenReturn(false);

        // Act
        OrderProcessingResult result =
                orderProcessingService.processOrder(order);

        // Assert
        assertEquals(
                OrderProcessingResult.PAYMENT_FAILED,
                result
        );

        // Verify
        verify(paymentGateway).charge(5000.0);

        verifyNoInteractions(
                orderRepository,
                notificationService
        );
    }

    @Test
    void shouldRetryNotificationUntilSuccessful() {

        // Arrange
        when(paymentGateway.charge(5000.0))
                .thenReturn(true);

        doThrow(new TransientNotificationException("Timeout"))
                .doThrow(new TransientNotificationException("Unavailable"))
                .doNothing()
                .when(notificationService)
                .send(any(NotificationRequest.class));

        // Act
        OrderProcessingResult result =
                orderProcessingService.processOrder(order);

        // Assert
        assertEquals(
                OrderProcessingResult.ORDER_PLACED,
                result
        );

        // Verify
        verify(paymentGateway, times(1))
                .charge(5000.0);

        verify(orderRepository, times(1))
                .save(order);

        verify(notificationService, times(3))
                .send(notificationCaptor.capture());

        assertEquals(3, notificationCaptor.getAllValues().size());
    }

    @Test
    void shouldPreserveOrderWhenNotificationRetriesExhausted() {

        // Arrange
        when(paymentGateway.charge(5000.0))
                .thenReturn(true);

        doThrow(new TransientNotificationException(
                "Notification service unavailable"
        )).when(notificationService)
                .send(any(NotificationRequest.class));

        // Act
        OrderProcessingResult result =
                orderProcessingService.processOrder(order);

        // Assert
        assertEquals(
                OrderProcessingResult.ORDER_PLACED_NOTIFICATION_FAILED,
                result
        );

        // Verify
        verify(paymentGateway, times(1))
                .charge(5000.0);

        verify(orderRepository, times(1))
                .save(order);

        verify(notificationService, times(3))
                .send(any(NotificationRequest.class));
    }

    @Test
    void shouldNotRetryNonTransientNotificationFailure() {

        // Arrange
        when(paymentGateway.charge(5000.0))
                .thenReturn(true);

        doThrow(new IllegalArgumentException("Invalid email"))
                .when(notificationService)
                .send(any(NotificationRequest.class));

        // Act and Assert
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> orderProcessingService.processOrder(order)
        );

        assertEquals("Invalid email", exception.getMessage());

        // Verify
        verify(paymentGateway, times(1))
                .charge(5000.0);

        verify(orderRepository, times(1))
                .save(order);

        verify(notificationService, times(1))
                .send(any(NotificationRequest.class));
    }

    @Test
    void shouldNotProceedWhenPaymentGatewayThrowsException() {

        // Arrange
        when(paymentGateway.charge(5000.0))
                .thenThrow(new RuntimeException(
                        "Payment gateway unavailable"
                ));

        // Act and Assert
        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> orderProcessingService.processOrder(order)
        );

        assertEquals(
                "Payment gateway unavailable",
                exception.getMessage()
        );

        // Verify
        verify(paymentGateway, times(1))
                .charge(5000.0);

        verifyNoInteractions(
                orderRepository,
                notificationService
        );
    }

    @Test
    void shouldNotSendNotificationWhenOrderPersistenceFails() {

        // Arrange
        when(paymentGateway.charge(5000.0))
                .thenReturn(true);

        doThrow(new RuntimeException("Database unavailable"))
                .when(orderRepository)
                .save(order);

        // Act and Assert
        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> orderProcessingService.processOrder(order)
        );

        assertEquals(
                "Database unavailable",
                exception.getMessage()
        );

        // Verify
        verify(paymentGateway, times(1))
                .charge(5000.0);

        verify(orderRepository, times(1))
                .save(order);

        verifyNoInteractions(notificationService);
    }

    @Test
    void shouldExecuteOrderProcessingInCorrectSequence() {

        // Arrange
        when(paymentGateway.charge(5000.0))
                .thenReturn(true);

        // Act
        OrderProcessingResult result =
                orderProcessingService.processOrder(order);

        // Assert
        assertEquals(
                OrderProcessingResult.ORDER_PLACED,
                result
        );

        // Ordered verification
        InOrder inOrder = inOrder(
                paymentGateway,
                orderRepository,
                notificationService
        );

        inOrder.verify(paymentGateway)
                .charge(5000.0);

        inOrder.verify(orderRepository)
                .save(order);

        inOrder.verify(notificationService)
                .send(any(NotificationRequest.class));
    }

    @Test
    void shouldDetectIncorrectVerificationOrder() {

        // Arrange
        when(paymentGateway.charge(5000.0))
                .thenReturn(true);

        // Act
        orderProcessingService.processOrder(order);

        InOrder inOrder = inOrder(
                paymentGateway,
                orderRepository,
                notificationService
        );

        // Verify notification first
        inOrder.verify(notificationService)
                .send(any(NotificationRequest.class));

        // Attempt to verify an earlier invocation
        assertThrows(
                VerificationInOrderFailure.class,
                () -> inOrder.verify(paymentGateway)
                        .charge(5000.0)
        );
    }

    @Test
    void shouldRetryNotificationInCorrectSequence() {

        // Arrange
        when(paymentGateway.charge(5000.0))
                .thenReturn(true);

        doThrow(new TransientNotificationException("Timeout"))
                .doThrow(new TransientNotificationException("Unavailable"))
                .doNothing()
                .when(notificationService)
                .send(any(NotificationRequest.class));

        // Act
        OrderProcessingResult result =
                orderProcessingService.processOrder(order);

        // Assert
        assertEquals(
                OrderProcessingResult.ORDER_PLACED,
                result
        );

        // Ordered verification
        InOrder inOrder = inOrder(
                paymentGateway,
                orderRepository,
                notificationService
        );

        inOrder.verify(paymentGateway)
                .charge(5000.0);

        inOrder.verify(orderRepository)
                .save(order);

        inOrder.verify(notificationService, times(3))
                .send(any(NotificationRequest.class));
    }

    @Test
    void shouldDemonstrateDifferenceBetweenNoMoreInteractions() {

        // Arrange
        when(paymentGateway.charge(5000.0))
                .thenReturn(true);

        // Act
        orderProcessingService.processOrder(order);

        InOrder inOrder = inOrder(
                paymentGateway,
                orderRepository,
                notificationService
        );

        inOrder.verify(paymentGateway)
                .charge(5000.0);

        // Deliberately skip repository verification

        inOrder.verify(notificationService)
                .send(any(NotificationRequest.class));

        // Ordered verification passes
        assertDoesNotThrow(
                () -> inOrder.verifyNoMoreInteractions()
        );

        // Regular verification fails
        assertThrows(
                NoInteractionsWanted.class,
                () -> verifyNoMoreInteractions(
                        paymentGateway,
                        orderRepository,
                        notificationService
                )
        );
    }
}