package com.tranquilonjoe.day10;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class NotificationServiceMockitoTest {

    @Mock
    private NotificationService notificationService;

    @Test
    void voidMethodDoesNothingByDefault() {

        assertDoesNotThrow(() ->
                notificationService.sendEmail(
                        "customer@example.com",
                        "Order successful"
                )
        );

        verify(notificationService).sendEmail(
                "customer@example.com",
                "Order successful"
        );
    }

    @Test
    void explicitlyStubVoidMethodWithDoNothing() {

        doNothing().when(notificationService)
                .sendEmail(anyString(), anyString());

        assertDoesNotThrow(() ->
                notificationService.sendEmail(
                        "customer@example.com",
                        "Order successful"
                )
        );

        verify(notificationService, times(1))
                .sendEmail(anyString(), anyString());
    }

    @Test
    void simulateNotificationFailure() {

        doThrow(new RuntimeException("SMTP server unavailable"))
                .when(notificationService)
                .sendEmail(anyString(), anyString());

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> notificationService.sendEmail(
                        "customer@example.com",
                        "Order successful"
                )
        );

        assertEquals(
                "SMTP server unavailable",
                exception.getMessage()
        );

        verify(notificationService, times(1))
                .sendEmail(anyString(), anyString());
    }

    @Test
    void captureNotificationUsingDoAnswer() {

        List<String> sentNotifications = new ArrayList<>();

        doAnswer(invocation -> {

            String email = invocation.getArgument(0);
            String message = invocation.getArgument(1);

            sentNotifications.add(email + ": " + message);

            return null;

        }).when(notificationService)
                .sendEmail(anyString(), anyString());

        notificationService.sendEmail(
                "customer@example.com",
                "Order successful"
        );

        notificationService.sendEmail(
                "admin@example.com",
                "New order received"
        );

        assertEquals(2, sentNotifications.size());

        assertEquals(
                "customer@example.com: Order successful",
                sentNotifications.get(0)
        );

        assertEquals(
                "admin@example.com: New order received",
                sentNotifications.get(1)
        );

        verify(notificationService, times(2))
                .sendEmail(anyString(), anyString());
    }

    @Test
    void anyStringDoesNotMatchNull() {

        List<String> capturedEmails = new ArrayList<>();

        doAnswer(invocation -> {
            capturedEmails.add(invocation.getArgument(0));
            return null;
        }).when(notificationService)
                .sendEmail(anyString(), anyString());

        notificationService.sendEmail("a@example.com", "Hello");
        notificationService.sendEmail("b@example.com", "Welcome");
        notificationService.sendEmail(null, "Good morning");

        assertEquals(2, capturedEmails.size());

        verify(notificationService, times(2))
                .sendEmail(anyString(), anyString());

        verify(notificationService)
                .sendEmail(isNull(), anyString());
    }


    @Test
    void simulateTemporaryNotificationFailure() {

        doThrow(new RuntimeException("SMTP unavailable"))
                .doNothing()
                .when(notificationService)
                .sendEmail(anyString(), anyString());

        // First attempt fails
        assertThrows(RuntimeException.class, () ->
                notificationService.sendEmail(
                        "customer@example.com", "Order successful"
                )
        );

        // Second attempt succeeds
        assertDoesNotThrow(() ->
                notificationService.sendEmail(
                        "customer@example.com", "Order successful"
                )
        );

        // Third attempt also succeeds
        assertDoesNotThrow(() ->
                notificationService.sendEmail(
                        "customer@example.com", "Order successful"
                )
        );

        verify(notificationService, times(3))
                .sendEmail(anyString(), anyString());
    }

    @Test
    void nullableMatcherAcceptsNull() {

        List<String> capturedEmails = new ArrayList<>();

        doAnswer(invocation -> {
            capturedEmails.add(invocation.getArgument(0));
            return null;
        }).when(notificationService)
                .sendEmail(nullable(String.class), anyString());

        notificationService.sendEmail("a@example.com", "Hello");
        notificationService.sendEmail(null, "Welcome");

        assertEquals(2, capturedEmails.size());
        assertEquals("a@example.com", capturedEmails.get(0));
        assertNull(capturedEmails.get(1));
    }
}