package com.logistics.order.service;

import com.logistics.order.dto.*;
import com.logistics.order.entity.Order;
import com.logistics.order.entity.StatusHistory;
import com.logistics.order.enums.OrderStatus;
import com.logistics.order.exception.InvalidStatusTransitionException;
import com.logistics.order.exception.OrderNotFoundException;
import com.logistics.order.repository.OrderRepository;
import com.logistics.order.repository.StatusHistoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final StatusHistoryRepository statusHistoryRepository;

    @Transactional
    public OrderResponse createOrder(CreateOrderRequest request) {
        Order order = Order.builder()
                .customerName(request.getCustomerName())
                .senderAddress(request.getSenderAddress())
                .deliveryAddress(request.getDeliveryAddress())
                .currentStatus(OrderStatus.CREATED)
                .build();

        Order saved = orderRepository.save(order);

        // Log first history entry
        statusHistoryRepository.save(StatusHistory.builder()
                .order(saved)
                .status(OrderStatus.CREATED)
                .changedAt(LocalDateTime.now())
                .build());

        return toOrderResponse(saved);
    }

    public OrderResponse getOrder(Long id) {
        return toOrderResponse(findOrderById(id));
    }

    public List<OrderResponse> getAllOrders() {
        return orderRepository.findAll()
                .stream()
                .map(this::toOrderResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public OrderResponse updateStatus(Long id, UpdateStatusRequest request) {
        Order order = findOrderById(id);
        OrderStatus newStatus = request.getStatus();

        if (!order.getCurrentStatus().canTransitionTo(newStatus)) {
            throw new InvalidStatusTransitionException(order.getCurrentStatus(), newStatus);
        }

        order.setCurrentStatus(newStatus);
        orderRepository.save(order);

        statusHistoryRepository.save(StatusHistory.builder()
                .order(order)
                .status(newStatus)
                .changedAt(LocalDateTime.now())
                .build());

        return toOrderResponse(order);
    }

    public List<StatusHistoryResponse> getOrderHistory(Long id) {
        findOrderById(id); // validates order exists
        return statusHistoryRepository.findByOrderIdOrderByChangedAtAsc(id)
                .stream()
                .map(h -> StatusHistoryResponse.builder()
                        .status(h.getStatus())
                        .changedAt(h.getChangedAt())
                        .build())
                .collect(Collectors.toList());
    }

    // ---- helpers ----

    private Order findOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException(id));
    }

    private OrderResponse toOrderResponse(Order order) {
        return OrderResponse.builder()
                .id(order.getId())
                .customerName(order.getCustomerName())
                .senderAddress(order.getSenderAddress())
                .deliveryAddress(order.getDeliveryAddress())
                .currentStatus(order.getCurrentStatus())
                .createdAt(order.getCreatedAt())
                .build();
    }
}