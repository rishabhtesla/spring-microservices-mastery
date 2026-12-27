package com.rishabh.microservices.order.web;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record CreateOrderRequest(
        @NotBlank String sku,
        @Min(1) int quantity,
        @NotNull @DecimalMin("0.00") BigDecimal total) {
}
