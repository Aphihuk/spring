package com.labshop.ecommerce.serve.repository;

import com.labshop.ecommerce.serve.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {}
