package com.example.ordersapi.dto;

import java.math.BigDecimal;
import java.time.Instant;

public class OrderResponse {

    private String orderId;
    private BigDecimal totalAmount;
    private int itemsCount;
    private Instant processedAt;

    public OrderResponse(String orderId, BigDecimal totalAmount, int itemsCount, Instant processedAt) {
        this.orderId = orderId;
        this.totalAmount = totalAmount;
        this.itemsCount = itemsCount;
        this.processedAt = processedAt;
    }

    public String getOrderId() {
        return orderId;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public int getItemsCount() {
        return itemsCount;
    }

    public Instant getProcessedAt() {
        return processedAt;
    }
}

