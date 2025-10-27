package tn.tp.dev.microservice_order.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.tp.dev.microservice_order.entities.Order;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByCustomerId(Long customerId);
}