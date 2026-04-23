package com.logistics.order.dto;

import com.logistics.order.enums.OrderStatus;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data @Builder
public class StatusHistoryResponse {
    private OrderStatus status;
    private LocalDateTime changedAt;
}