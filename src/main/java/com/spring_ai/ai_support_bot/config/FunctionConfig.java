package com.spring_ai.ai_support_bot.config;

import com.spring_ai.ai_support_bot.model.OrderResponse;
import com.spring_ai.ai_support_bot.service.OrderService;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Service;

@Service
public class FunctionConfig {

    @Autowired
    private OrderService orderService;

    @Tool(description = "get order status, tracking info and delivery estimates")
    public OrderResponse getOrderStatus(
            @ToolParam(description = "order id to check") String orderId){
        return orderService.getOrderStatus(orderId);
    }
}
