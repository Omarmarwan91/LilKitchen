package com.exampl.LilKitchen.order.repository;

import com.exampl.LilKitchen.order.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
