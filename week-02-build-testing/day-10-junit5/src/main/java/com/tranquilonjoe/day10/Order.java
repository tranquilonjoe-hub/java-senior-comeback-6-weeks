package com.tranquilonjoe.day10;

import java.math.BigDecimal;

public record Order(
        String orderId,
        String email,
        BigDecimal amount
) {
}