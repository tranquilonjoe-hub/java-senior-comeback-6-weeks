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
public class OrderServiceMockitoTest {

    @Mock
    PaymentGateway gateway;

    @InjectMocks
    OrderService service;

    @Test
    void shouldProcessPaymentSuccessfully() {

        // Arrange
        when(gateway.charge(1500.00)).thenReturn(true);


        // Act
        boolean result = service.processPayment(1500.00);

        // Assert
        assertTrue(result);

        verify(gateway).charge(1500.0);
    }

    @Test
    void shouldRejectNegativePaymentWithoutCallingGateway() {

        // Act + Assert
        assertThrows(IllegalArgumentException.class,
                () -> service.processPayment(-100.0)
        );

        // Verify no gateway interaction
        verifyNoInteractions(gateway);
    }

    @Test
    void shouldHandleDeclinedPayment() {

        // Arrange
        when(gateway.charge(1500.0)).thenReturn(false);

        // Act
        boolean result = service.processPayment(1500.0);

        // Assert
        assertFalse(result);

        // Verify
        verify(gateway, times(1)).charge(1500.0);
    }


    @Test
    void shouldPropagatePaymentGatewayException() {

        // Arrange
        when(gateway.charge(1500.0))
                .thenThrow(new RuntimeException("Payment gateway timeout"));

        // Act + Assert
        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> service.processPayment(1500.0)
        );

        assertEquals("Payment gateway timeout", exception.getMessage());

        // Verify
        verify(gateway, times(1)).charge(1500.0);
    }

    @Test
    void shouldCapturePaymentAmount() {

        // Arrange
        when(gateway.charge(anyDouble())).thenReturn(true);

        // Act
        boolean result =  service.processPayment(1500.0);

        // Capture
        ArgumentCaptor<Double> captor = ArgumentCaptor.forClass(Double.class);

        verify(gateway).charge(captor.capture());

        // Assert
        assertTrue(result);
        assertEquals(1500.0,captor.getValue());
    }

}
