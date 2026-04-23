package com.logistics.order.dto;

import com.logistics.order.enums.OrderStatus;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data @Builder
public class OrderResponse {
    private Long id;
    private String customerName;
    private String senderAddress;
    private String deliveryAddress;
    private OrderStatus currentStatus;
    private LocalDateTime createdAt;
}