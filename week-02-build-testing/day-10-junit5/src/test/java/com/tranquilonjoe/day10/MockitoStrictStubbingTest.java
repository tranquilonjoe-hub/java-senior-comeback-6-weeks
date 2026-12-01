package com.tranquilonjoe.day10;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.exceptions.verification.TooManyActualInvocations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.STRICT_STUBS)
class MockitoStrictStubbingTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private NotificationService notificationService;

    @InjectMocks
    private OrderProcessingService orderProcessingService;

    @Mock
    private PaymentGateway paymentGateway;

    @Test
    void shouldHaveNoPaymentInteractions() {

        verifyNoInteractions(paymentGateway);
    }

    @Test
    void shouldUseConfiguredStubbing() {

        // Arrange
        when(paymentGateway.charge(5000.0))
                .thenReturn(true);

        // Act
        boolean result = paymentGateway.charge(5000.0);

        // Assert
        assertTrue(result);
    }

    @Test
    void shouldAllowUnusedLenientStubbing() {

        // Arrange
        lenient()
                .when(paymentGateway.charge(5000.0))
                .thenReturn(true);

        // Assert
        verifyNoInteractions(paymentGateway);
    }

    @Test
    void shouldProcessOrderWithExactArgumentStubbing() {

        // Arrange
        Order order = new Order(
                "ORD-102",
                "customer@example.com",
                new BigDecimal("6000.00")
        );

        when(paymentGateway.charge(6000.0))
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
        verify(paymentGateway).charge(6000.0);
        verify(orderRepository).save(order);

        verify(notificationService)
                .send(any(NotificationRequest.class));
    }

    @Test
    void shouldValidateExactAmountWithBroadStubbing() {

        // Arrange
        Order order = new Order(
                "ORD-102",
                "customer@example.com",
                new BigDecimal("6000.00")
        );

        when(paymentGateway.charge(anyDouble()))
                .thenReturn(true);

        // Act
        OrderProcessingResult result =
                orderProcessingService.processOrder(order);

        // Assert
        assertEquals(
                OrderProcessingResult.ORDER_PLACED,
                result
        );

        // Verify exact business argument
        verify(paymentGateway).charge(6000.0);

        verify(orderRepository).save(order);

        verify(notificationService)
                .send(any(NotificationRequest.class));
    }

    @Test
    void shouldAutomaticallyVerifyUsedStrictStubbing() {

        // Arrange
        when(paymentGateway.charge(6000.0))
                .thenReturn(true);

        // Act
        boolean result = paymentGateway.charge(6000.0);

        // Assert
        assertTrue(result);

        // No explicit verify() invocation
        verifyNoMoreInteractions(paymentGateway);
    }

    @Test
    void shouldNotConfuseAutomaticVerificationWithInvocationCount() {

        // Arrange
        when(paymentGateway.charge(6000.0))
                .thenReturn(true);

        // Act
        paymentGateway.charge(6000.0);
        paymentGateway.charge(6000.0);

        // Automatic verification passes
        assertDoesNotThrow(
                () -> verifyNoMoreInteractions(paymentGateway)
        );

        // Explicit invocation count verification fails
        assertThrows(
                TooManyActualInvocations.class,
                () -> verify(paymentGateway, times(1))
                        .charge(6000.0)
        );

        // Correct invocation count verification passes
        verify(paymentGateway, times(2))
                .charge(6000.0);
    }
}