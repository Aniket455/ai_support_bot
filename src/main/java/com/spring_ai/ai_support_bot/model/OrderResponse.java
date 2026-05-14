package com.spring_ai.ai_support_bot.model;

public record OrderResponse(
        String orderId,
        String status,
        String estimatedDelivery,
        String trackingNumber,
        String customerName,
        double totalAmount
) {}
