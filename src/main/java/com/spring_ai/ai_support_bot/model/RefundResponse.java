package com.spring_ai.ai_support_bot.model;

public record RefundResponse(
        String orderId,
        String refundStatus,
        double refundAmount,
        String estimatedDate
) {}
