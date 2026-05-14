package com.spring_ai.ai_support_bot.model;
public record CancelResponse(
        boolean success,
        String message,
        String orderId,
        double refundAmount
) {}
