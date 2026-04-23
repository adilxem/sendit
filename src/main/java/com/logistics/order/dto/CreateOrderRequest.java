package com.logistics.order.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateOrderRequest {

    @NotBlank(message = "Customer name is required")
    private String customerName;

    @NotBlank(message = "Sender address is required")
    private String senderAddress;

    @NotBlank(message = "Delivery address is required")
    private String deliveryAddress;
}