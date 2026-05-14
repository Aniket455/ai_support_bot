package com.spring_ai.ai_support_bot.model;

// Return Order Tool - Input/Output
public record ReturnRequest(
        String orderId,
        String reason
) {}
