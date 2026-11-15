package com.tranquilonjoe.day10;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.Duration;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

public class OrderServiceTest {

    OrderService service;

    static Stream<Arguments> validOrders() {
        return Stream.of(
                Arguments.of(100.0, 2, 200.0),
                Arguments.of(250.0, 3, 750.0),
                Arguments.of(99.5, 2, 199.0),
                Arguments.of(50.0, 1, 50.0)
        );
    }

    @BeforeEach
    void setUp() {
        service = new OrderService();
    }


    @Test
    void shouldCalculateTotalForValidPriceAndQuantity() {

        // Act
        double actualTotal = service.calculateTotal(250.0, 3);

        // Assert
        assertEquals(750.0, actualTotal);
    }


    @ParameterizedTest
    @CsvSource({
            "100.0, 2, 200.0",
            "250.0, 3, 750.0",
            "99.5,  2, 199.0",
            "50.0,  1, 50.0"
    })
    void shouldCalculateTotalForDifferentOrders(
            double price,
            int quantity,
            double expectedTotal
    ) {

        // Act
        double actualTotal = service.calculateTotal(price, quantity);

        // Assert
        assertEquals(expectedTotal, actualTotal);
    }

    @DisplayName("Calculate order total using MethodSource")
    @ParameterizedTest(
            name = "[{index}] Price: {0}, Quantity: {1}, Expected: {2}"
    )
    @MethodSource("validOrders")
    void shouldCalculateTotalUsingMethodSource(
            double price,
            int quantity,
            double expectedTotal) {

        // Act
        double actualTotal = service.calculateTotal(price, quantity);

        // Assert
        assertEquals(expectedTotal, actualTotal);
    }

    @Test
    @DisplayName("Calculate totals for multiple valid orders")
    void shouldCalculateMultipleOrderTotals() {

        // Act
        double firstTotal = service.calculateTotal(100.0, 2);
        double secondTotal = service.calculateTotal(250.0, 3);
        double thirdTotal = service.calculateTotal(50.0, 4);

        // Assert
        assertAll(
                "Order total calculations",
                () -> assertEquals(200.0, firstTotal),
                () -> assertEquals(750.0, secondTotal),
                () -> assertEquals(200.0, thirdTotal)
        );
    }

    @Test
    @DisplayName("Operation completes within 500 milliseconds")
    void shouldCompleteWithinTimeout() {

        assertTimeout(
                Duration.ofMillis(500),
                () -> Thread.sleep(100)
        );
    }


    @Tag("unit")
    @Nested
    @DisplayName("Valid order scenarios")
    class ValidOrderTests {

        @Test
        @DisplayName("Calculate total for a valid order")
        void shouldCalculateValidOrder() {
            double actual = service.calculateTotal(100.0, 2);

            assertEquals(200.0, actual);
        }
    }

    @Nested
    @DisplayName("Invalid price scenarios")
    class InvalidPriceTests {

        @Test
        void shouldRejectNegativePrice() {

            // Act
            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> service.calculateTotal(-100.0, 3));

            // Assert

            assertEquals(
                    "Price must be greater than zero",
                    exception.getMessage());

        }
    }

    @Nested
    @DisplayName("Invalid quantity scenarios")
    class InvalidQuantityTests {

        @Test
        void shouldRejectNegativeQuantity() {

            // Act
            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> service.calculateTotal(250.0, -3)
            );

            // Assert
            assertEquals(
                    "Quantity must be greater than zero",
                    exception.getMessage()
            );
        }

        @Test
        void shouldRejectZeroQuantity() {

            // Act
            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> service.calculateTotal(250.00, 0));

            // Assert
            assertEquals(
                    "Quantity must be greater than zero",
                    exception.getMessage());

        }

        @ParameterizedTest
        @ValueSource(ints = {-1, -3, -10, 0, -100})
        void shouldRejectInvalidQuantities(int quantity) {

            // Act
            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> service.calculateTotal(250.00, quantity)
            );

            // Assert
            assertEquals(
                    "Quantity must be greater than zero",
                    exception.getMessage());
        }

    }

}