package com.spring_ai.ai_support_bot.model;
// Cancel Order Tool - Input/Output
public record CancelRequest(
        String orderId,
        String reason
) {}
