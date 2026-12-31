package com.sarfarazcodes.orderservice.repository;

import com.sarfarazcodes.orderservice.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {

}
