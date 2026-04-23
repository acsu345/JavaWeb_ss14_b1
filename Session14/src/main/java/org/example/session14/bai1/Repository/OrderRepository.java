package org.example.session14.bai1.Repository;

import org.example.session14.bai1.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}