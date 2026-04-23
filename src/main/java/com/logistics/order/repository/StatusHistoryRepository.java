package com.logistics.order.repository;

import com.logistics.order.entity.StatusHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StatusHistoryRepository extends JpaRepository<StatusHistory, Long> {
    List<StatusHistory> findByOrderIdOrderByChangedAtAsc(Long orderId);
}